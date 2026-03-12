package com.my.education.kafka_education.infrastructure.persistence.post.mapper;

import com.my.education.kafka_education.domain.post.modal.Post;
import com.my.education.kafka_education.infrastructure.persistence.post.entity.PostEntity;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface PostPersistMapper {

    PostEntity toEntity(Post post);

    Post toModal(PostEntity postEntity);
}
