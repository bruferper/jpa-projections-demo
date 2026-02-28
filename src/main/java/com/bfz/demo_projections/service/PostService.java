package com.bfz.demo_projections.service;

import com.bfz.demo_projections.dto.PostFilterDto;
import com.bfz.demo_projections.entity.Post;
import com.bfz.demo_projections.projection.PostSummary;
import com.bfz.demo_projections.repository.PostRepository;
import com.bfz.demo_projections.repository.spec.PostSpec;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PostService {

    private final PostRepository postRepository;

    public PostService(PostRepository postRepository) {
        this.postRepository = postRepository;
    }

    public List<Post> findAll() {
        return postRepository.findAll();
    }

    public Page<PostSummary> getPostSummary(PostFilterDto postFilterDto) {
        Specification<Post> spec = Specification
                .where(PostSpec.titleContains(postFilterDto.title()))
                .and(PostSpec.authorNameContains(postFilterDto.authorName()));
        Pageable pageable = PageRequest.of(postFilterDto.page(), postFilterDto.size());
        return postRepository.findBy(spec, query -> query
                .as(PostSummary.class)
                .page(pageable)
        );
    }

}
