package com.bfz.demo_projections.projection;

import java.util.List;

public interface PostSummary {

    Long getId();
    String getTitle();
    AuthorSummary getAuthor();
    List<TagSummary> getTags();
    List<CategorySummary> getCategories();

}
