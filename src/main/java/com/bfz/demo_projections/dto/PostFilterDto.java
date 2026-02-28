package com.bfz.demo_projections.dto;

public record PostFilterDto(
        String title,
        String authorName,
        Integer page,
        Integer size
) { }
