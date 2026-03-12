package com.my.education.kafka_education.application.post.service.iml;

import com.my.education.kafka_education.application.broker.service.MessageBrokerService;
import com.my.education.kafka_education.application.post.service.PostService;
import com.my.education.kafka_education.domain.post.modal.Post;
import com.my.education.kafka_education.domain.post.repository.PostRepository;

public class PostServiceImpl implements PostService {

    private final MessageBrokerService messageBrokerService;
    private final PostRepository postRepository;

    public PostServiceImpl(final PostRepository postRepository,
                           final MessageBrokerService messageBrokerService) {
        this.postRepository = postRepository;
        this.messageBrokerService = messageBrokerService;
    }

    @Override
    public void add(final String text) {
        final Post post = new Post();
        post.setMessage(text);
        messageBrokerService.sendMessage(text);
        postRepository.save(post);
    }

    @Override
    public void updateMessage(final long id, final String message) {
        postRepository.findById(id)
                .ifPresent(post -> {
                    post.setMessage(message);
                    postRepository.save(post);
                });
    }
}
