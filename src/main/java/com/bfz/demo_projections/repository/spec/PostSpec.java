package com.bfz.demo_projections.repository.spec;

import com.bfz.demo_projections.entity.Author;
import com.bfz.demo_projections.entity.Post;
import jakarta.persistence.criteria.Join;
import org.springframework.data.jpa.domain.Specification;

public class PostSpec {

    public static Specification<Post> titleContains(String keyword) {
        return (root, query, criteriaBuilder) -> {
            if (keyword == null || keyword.isEmpty()) return null;
            return criteriaBuilder.like(criteriaBuilder.lower(root.get("title")), "%" + keyword.toLowerCase() + "%");
        };
    }

    public static Specification<Post> authorNameContains(String authorName) {
        return (root, query, criteriaBuilder) -> {
            if (authorName == null || authorName.isBlank()) return null;
            Join<Post, Author> authorJoin = root.join("author");
            return criteriaBuilder.like(
                    criteriaBuilder.lower(authorJoin.get("name")), "%" + authorName.toLowerCase() + "%"
            );
        };
    }

}
