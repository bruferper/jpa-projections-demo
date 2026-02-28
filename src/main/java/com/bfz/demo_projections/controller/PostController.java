package com.bfz.demo_projections.controller;

import com.bfz.demo_projections.dto.PostFilterDto;
import com.bfz.demo_projections.entity.Post;
import com.bfz.demo_projections.projection.PostSummary;
import com.bfz.demo_projections.service.PostService;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/posts")
public class PostController {

    private final PostService postService;

    public PostController(PostService postService) {
        this.postService = postService;
    }

    @GetMapping
    public ResponseEntity<List<Post>> findAll() {
        return ResponseEntity.ok(postService.findAll());
    }

    @GetMapping("/summary")
    public ResponseEntity<Page<PostSummary>> findAllSummary(
            @RequestParam(required = false) String title,
            @RequestParam(required = false) String authorName,
            @RequestParam(defaultValue = "0") Integer page,
            @RequestParam(defaultValue = "5") Integer size
    ) {
        return ResponseEntity.ok(postService.getPostSummary(new PostFilterDto(title, authorName, page, size)));
    }

}
