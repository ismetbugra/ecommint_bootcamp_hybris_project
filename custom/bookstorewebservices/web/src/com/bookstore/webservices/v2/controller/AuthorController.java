package com.bookstore.webservices.v2.controller;

import com.bookstore.core.event.AuthorBooksViewedEvent;
import com.bookstore.core.model.AuthorBooksViewCountModel;
import com.bookstore.core.model.BookModel;
import com.bookstore.webservices.v2.dto.BookWsDTO;
import com.bookstore.webservices.v2.dto.AuthorBooksResponseDTO;

import de.hybris.platform.servicelayer.event.EventService;
import de.hybris.platform.servicelayer.model.ModelService;
import de.hybris.platform.servicelayer.search.FlexibleSearchService;
import de.hybris.platform.servicelayer.search.SearchResult;
import de.hybris.platform.webservicescommons.mapping.DataMapper;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/authors")
@Tag(name = "Authors", description = "Author related operations")
public class AuthorController {

    @Autowired
    private FlexibleSearchService flexibleSearchService;

    @Autowired
    private EventService eventService;

    @Autowired
    private ModelService modelService;

    @Autowired
    private DataMapper dataMapper;

    private static final String BOOKS_BY_AUTHOR_QUERY =
            "SELECT {b.pk} FROM {Book AS b JOIN Author AS a ON {b.author}={a.pk}} WHERE {a.name}=?authorName";

    private static final String VC_QUERY =
            "SELECT {v.pk} FROM {AuthorBooksViewCount AS v JOIN Author AS a ON {v.author}={a.pk}} WHERE {a.name}=?authorName";

    @GetMapping("/{authorName}/books")
    @Operation(summary = "Get all books by a specific author", description = "Returns a list of books for the given author name")
    public AuthorBooksResponseDTO getAuthorBooks(@PathVariable final String authorName,
                                                 @RequestParam(name = "baseSite") final String baseSite,
                                                 @RequestParam(name = "fields", defaultValue = "DEFAULT") final String fields) {

        final Map<String, Object> params = new HashMap<>();
        params.put("authorName", authorName);

        // 1) Kitapları al
        final SearchResult<BookModel> booksResult = flexibleSearchService.search(BOOKS_BY_AUTHOR_QUERY, params);

        // 2) Event publish
        eventService.publishEvent(new AuthorBooksViewedEvent(authorName));

        // 3) Görüntülenme sayısını al ve artır
        Integer displayCount = 0;
        try {
            final SearchResult<AuthorBooksViewCountModel> vcResult = flexibleSearchService.search(VC_QUERY, params);

            AuthorBooksViewCountModel vcModel;
            if (!vcResult.getResult().isEmpty()) {
                vcModel = vcResult.getResult().get(0);
                final Integer oldCount = vcModel.getViewCount() == null ? 0 : vcModel.getViewCount();
                vcModel.setViewCount(oldCount + 1);
                modelService.save(vcModel);
                displayCount = vcModel.getViewCount();
            } else {
                // Yeni model oluştur
                vcModel = modelService.create(AuthorBooksViewCountModel.class);
                if (!booksResult.getResult().isEmpty()) {
                    vcModel.setAuthor(booksResult.getResult().get(0).getAuthor());
                }
                vcModel.setViewCount(1);
                modelService.save(vcModel);
                displayCount = 1;
            }
        } catch (final Exception e) {
            // hata olursa displayCount 0 kalır
        }

        // 4) DTO map
        final List<BookWsDTO> booksDto = dataMapper.mapAsList(booksResult.getResult(), BookWsDTO.class, fields);

        final AuthorBooksResponseDTO response = new AuthorBooksResponseDTO();
        response.setBooks(booksDto);
        response.setAuthorBooksDisplayCount(displayCount);

        return response;
    }
}
