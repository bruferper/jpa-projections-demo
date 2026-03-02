package com.bfz.demo_projections.projection;

import org.springframework.beans.factory.annotation.Value;

import java.time.LocalDateTime;

public interface CategorySummary {

    LocalDateTime getAssignedDate();
    @Value("#{target.category.name}")
    String getName();

}

