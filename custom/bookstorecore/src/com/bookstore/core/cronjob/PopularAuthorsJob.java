package com.bookstore.core.cronjob;

import com.bookstore.core.model.PopularAuthorsCronJobModel;
import com.bookstore.core.model.PopularAuthorModel;
import com.bookstore.core.model.AuthorModel;
import com.bookstore.core.model.AuthorBooksViewCountModel;

import de.hybris.platform.servicelayer.cronjob.AbstractJobPerformable;
import de.hybris.platform.servicelayer.cronjob.PerformResult;
import de.hybris.platform.cronjob.enums.CronJobResult;
import de.hybris.platform.cronjob.enums.CronJobStatus;
import de.hybris.platform.servicelayer.model.ModelService;
import de.hybris.platform.servicelayer.search.FlexibleSearchQuery;
import de.hybris.platform.servicelayer.search.FlexibleSearchService;
import de.hybris.platform.servicelayer.search.SearchResult;

import java.util.*;

public class PopularAuthorsJob extends AbstractJobPerformable<PopularAuthorsCronJobModel> {

    private FlexibleSearchService flexibleSearchService;
    private ModelService modelService;

    @Override
    public PerformResult perform(PopularAuthorsCronJobModel cronJob) {

        Date oneWeekAgo = new Date(System.currentTimeMillis() - 7L * 24 * 60 * 60 * 1000);

        // Önce PopularAuthor tablosunu temizle
        String deleteQueryStr = "SELECT {pk} FROM {PopularAuthor}";
        FlexibleSearchQuery deleteQuery = new FlexibleSearchQuery(deleteQueryStr);
        SearchResult<PopularAuthorModel> oldPopulars = flexibleSearchService.search(deleteQuery);
        if (!oldPopulars.getResult().isEmpty()) {
            modelService.removeAll(oldPopulars.getResult());
            System.out.println("Deleted old PopularAuthor records: " + oldPopulars.getResult().size());
        }

        // Son 7 günün AuthorBooksViewCount kayıtları
        String queryStr = "SELECT {abvc.pk} " +
                "FROM {AuthorBooksViewCount AS abvc} " +
                "WHERE {abvc.modifiedtime} >= ?sevenDaysAgo";

        FlexibleSearchQuery query = new FlexibleSearchQuery(queryStr);
        query.addQueryParameter("sevenDaysAgo", oneWeekAgo);

        SearchResult<AuthorBooksViewCountModel> searchResult = flexibleSearchService.search(query);
        List<AuthorBooksViewCountModel> results = searchResult.getResult();

        if (results.isEmpty()) {
            System.out.println("No authors found in the last 7 days.");
            return new PerformResult(CronJobResult.SUCCESS, CronJobStatus.FINISHED);
        }

        // Author bazında toplam viewCount hesapla
        Map<AuthorModel, Integer> authorViews = new HashMap<>();
        for (AuthorBooksViewCountModel abvc : results) {
            AuthorModel author = abvc.getAuthor();
            Integer count = abvc.getViewCount() != null ? abvc.getViewCount() : 0;
            authorViews.put(author, authorViews.getOrDefault(author, 0) + count);
        }

        // Top 5 yazar
        authorViews.entrySet().stream()
                .sorted(Map.Entry.<AuthorModel, Integer>comparingByValue().reversed())
                .limit(5)
                .forEach(entry -> {
                    PopularAuthorModel popular = modelService.create(PopularAuthorModel.class);
                    popular.setAuthor(entry.getKey());
                    popular.setViewCount(entry.getValue());
                    popular.setRecordDate(new Date());
                    modelService.save(popular);
                    System.out.println("Added popular author: " + entry.getKey().getName() +
                            " with views: " + entry.getValue());
                });

        return new PerformResult(CronJobResult.SUCCESS, CronJobStatus.FINISHED);
    }

    // Setter injection
    public void setFlexibleSearchService(FlexibleSearchService flexibleSearchService) {
        this.flexibleSearchService = flexibleSearchService;
    }

    public void setModelService(ModelService modelService) {
        this.modelService = modelService;
    }
}
