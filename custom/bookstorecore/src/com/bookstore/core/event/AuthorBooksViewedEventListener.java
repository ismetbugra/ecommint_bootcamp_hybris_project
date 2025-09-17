package com.bookstore.core.event;

import com.bookstore.core.event.AuthorBooksViewedEvent;
import com.bookstore.core.model.AuthorModel;
import com.bookstore.core.model.AuthorBooksViewCountModel;

import de.hybris.platform.servicelayer.event.impl.AbstractEventListener;
import de.hybris.platform.servicelayer.model.ModelService;
import de.hybris.platform.servicelayer.search.FlexibleSearchQuery;
import de.hybris.platform.servicelayer.search.FlexibleSearchService;
import de.hybris.platform.servicelayer.search.SearchResult;

import org.apache.log4j.Logger;

public class AuthorBooksViewedEventListener extends AbstractEventListener<AuthorBooksViewedEvent> {

    private static final Logger LOG = Logger.getLogger(AuthorBooksViewedEventListener.class);

    private ModelService modelService;
    private FlexibleSearchService flexibleSearchService;

    @Override
    protected void onEvent(final AuthorBooksViewedEvent event) {
        final String authorName = event.getAuthorName();
        if (authorName == null) {
            LOG.warn("Author name is null in AuthorBooksViewedEvent");
            return;
        }

        // 1) AuthorModel bul
        final String authorQuery = "SELECT {a.pk} FROM {Author AS a} WHERE {a.name}=?authorName";
        final FlexibleSearchQuery fqAuthor = new FlexibleSearchQuery(authorQuery);
        fqAuthor.addQueryParameter("authorName", authorName);
        final AuthorModel author = flexibleSearchService.<AuthorModel>searchUnique(fqAuthor);

        if (author == null) {
            LOG.warn("Author not found: " + authorName);
            return;
        }

        // 2) AuthorBooksViewCountModel varsa al (JENERİK kullanıyoruz)
        final String vcQuery = "SELECT {v.pk} FROM {AuthorBooksViewCount AS v} WHERE {v.author}=?author";
        final FlexibleSearchQuery fqVc = new FlexibleSearchQuery(vcQuery);
        fqVc.addQueryParameter("author", author);

        AuthorBooksViewCountModel vcModel = null;

        // search()'ı jenerikle çağırarak SearchResult tipini elde ediyoruz
        final SearchResult<AuthorBooksViewCountModel> searchResult =
                flexibleSearchService.<AuthorBooksViewCountModel>search(fqVc);

        if (searchResult != null && !searchResult.getResult().isEmpty()) {
            vcModel = searchResult.getResult().get(0);
        }

        // 3) Oluştur veya artır
        if (vcModel == null) {
            vcModel = modelService.create(AuthorBooksViewCountModel.class);
            vcModel.setAuthor(author);
            vcModel.setViewCount(Integer.valueOf(1));
            LOG.info("Created new view-count record for author: " + authorName);
        } else {
            final Integer old = vcModel.getViewCount() == null ? 0 : vcModel.getViewCount();
            vcModel.setViewCount(old + 1);
            LOG.info("Incremented view-count for author " + authorName + " to " + vcModel.getViewCount());
        }

        modelService.save(vcModel);
    }

    // Spring setter injection
    public void setModelService(final ModelService modelService) {
        this.modelService = modelService;
    }

    public void setFlexibleSearchService(final FlexibleSearchService flexibleSearchService) {
        this.flexibleSearchService = flexibleSearchService;
    }
}
