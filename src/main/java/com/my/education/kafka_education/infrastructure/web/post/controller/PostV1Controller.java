package com.my.education.kafka_education.infrastructure.web.post.controller;

import com.my.education.kafka_education.infrastructure.web.post.dto.PostCreateDto;
import com.my.education.kafka_education.infrastructure.web.post.facade.PostFacade;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/posts")
@RequiredArgsConstructor
public class PostV1Controller {

    private final PostFacade postFacade;

    @PostMapping
    public void create(@RequestBody final PostCreateDto post) {
        postFacade.create(post.text());
    }

    @PutMapping("/{id}")
    public void update(@PathVariable final long id,
                       @RequestBody final PostCreateDto post) {
        postFacade.updateMessage(id, post.text());
    }
}
