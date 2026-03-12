package com.my.education.kafka_education.domain.user.repository;

import com.my.education.kafka_education.domain.user.model.User;

import java.util.List;
import java.util.Optional;

public interface UserRepository {

    List<User> findAll();

    User save(User user);

    Optional<User> findById(long id);

    Optional<User> findByEmail(String email);
}
