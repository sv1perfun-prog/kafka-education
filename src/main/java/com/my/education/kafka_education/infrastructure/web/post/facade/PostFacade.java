package com.my.education.kafka_education.infrastructure.web.post.facade;

import com.my.education.kafka_education.application.post.service.PostService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@AllArgsConstructor
public class PostFacade {

    private PostService postService;

    public void create(final String text) {
        postService.add(text);
    }

    public void updateMessage(final long id, final String text) {
        postService.updateMessage(id, text);
    }
}
