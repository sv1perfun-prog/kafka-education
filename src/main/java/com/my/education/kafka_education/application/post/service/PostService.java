package com.my.education.kafka_education.application.post.service;

public interface PostService {
    void add(String message);

    void updateMessage(long id, String message);
}
