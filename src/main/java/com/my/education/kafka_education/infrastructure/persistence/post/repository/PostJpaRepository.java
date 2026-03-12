package com.my.education.kafka_education.infrastructure.persistence.post.repository;

import com.my.education.kafka_education.infrastructure.persistence.post.entity.PostEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PostJpaRepository extends JpaRepository<PostEntity, Long> {
}
