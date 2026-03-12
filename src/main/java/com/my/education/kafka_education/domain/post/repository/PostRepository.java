package com.my.education.kafka_education.domain.post.repository;

import com.my.education.kafka_education.domain.post.modal.Post;

import java.util.Optional;

public interface PostRepository {
    Post save(Post post);

    Optional<Post> findById(long id);
}
