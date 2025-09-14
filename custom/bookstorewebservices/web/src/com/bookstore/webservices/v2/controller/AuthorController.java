package com.bookstore.webservices.v2.controller;

import com.bookstore.core.model.BookModel;
import com.bookstore.webservices.v2.dto.BookWsDTO;
import de.hybris.platform.servicelayer.search.FlexibleSearchService;
import de.hybris.platform.servicelayer.search.SearchResult;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/authors")  // /v2 prefix'i extension tarafından ekleniyor
@Tag(name = "Authors", description = "Author related operations")
public class AuthorController extends BaseController {  // ✅ BaseController'dan extend et

    @Autowired
    private FlexibleSearchService flexibleSearchService;

    @GetMapping("/{authorName}/books")
    @Operation(summary = "Get all books by a specific author", description = "Returns a list of books for the given author name")
    public List<BookWsDTO> getAuthorBooks(@PathVariable String authorName,
                                          @RequestParam(name = "baseSite") String baseSite,
                                          @RequestParam(defaultValue = DEFAULT_FIELD_SET) final String fields) {

        // ✅ Doğru FlexibleSearch
        String query = "SELECT {b.pk} " +
                "FROM {Book AS b JOIN Author AS a ON {b.author}={a.pk}} " +
                "WHERE {a.name}=?authorName";

        Map<String, Object> params = new HashMap<>();
        params.put("authorName", authorName);

        SearchResult<BookModel> result = flexibleSearchService.search(query, params);

        // ✅ BookModel → BookWsDTO mapping
        return getDataMapper().mapAsList(result.getResult(), BookWsDTO.class, fields);
    }
}
