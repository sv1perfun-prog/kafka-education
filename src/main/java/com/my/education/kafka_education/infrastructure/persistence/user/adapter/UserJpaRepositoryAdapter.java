package com.my.education.kafka_education.infrastructure.persistence.user.adapter;

import com.my.education.kafka_education.domain.user.model.User;
import com.my.education.kafka_education.domain.user.repository.UserRepository;
import com.my.education.kafka_education.infrastructure.persistence.user.entity.UserEntity;
import com.my.education.kafka_education.infrastructure.persistence.user.repository.UserJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
@RequiredArgsConstructor
public class UserJpaRepositoryAdapter implements UserRepository {

    final UserJpaRepository userJpaRepository;
    final UserPersistenceMapper userPersistenceMapper;

    @Override
    public List<User> findAll() {
        return userJpaRepository.findAll()
                .stream()
                .map(userPersistenceMapper::toUser)
                .toList();
    }

    @Override
    public User save(final User user) {
        final UserEntity userEntity = userPersistenceMapper.toUserEntity(user);
        final UserEntity userSaved = userJpaRepository.save(userEntity);
        return userPersistenceMapper.toUser(userSaved);
    }

    @Override
    public Optional<User> findById(long id) {
        return userJpaRepository.findById(id)
                .map(userPersistenceMapper::toUser);
    }

    @Override
    public Optional<User> findByEmail(final String email) {
        return userJpaRepository.findByEmail(email)
                .map(userPersistenceMapper::toUser);
    }
}
