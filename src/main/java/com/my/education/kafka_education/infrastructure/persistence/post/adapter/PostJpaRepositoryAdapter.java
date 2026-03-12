package com.my.education.kafka_education.infrastructure.persistence.post.adapter;

import com.my.education.kafka_education.domain.post.modal.Post;
import com.my.education.kafka_education.domain.post.repository.PostRepository;
import com.my.education.kafka_education.infrastructure.persistence.post.entity.PostEntity;
import com.my.education.kafka_education.infrastructure.persistence.post.mapper.PostPersistMapper;
import com.my.education.kafka_education.infrastructure.persistence.post.repository.PostJpaRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
@AllArgsConstructor
public class PostJpaRepositoryAdapter implements PostRepository {

    private final PostJpaRepository postJpaRepository;
    private final PostPersistMapper postPersistMapper;

    @Override
    public Post save(Post post) {
        final PostEntity entity = postPersistMapper.toEntity(post);
        return postPersistMapper.toModal(postJpaRepository.save(entity));
    }

    @Override
    public Optional<Post> findById(long id) {
        return postJpaRepository.findById(id)
                .map(postPersistMapper::toModal);
    }
}
