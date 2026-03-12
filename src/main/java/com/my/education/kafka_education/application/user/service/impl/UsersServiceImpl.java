package com.my.education.kafka_education.application.user.service.impl;

import com.my.education.kafka_education.application.auth.port.out.PasswordHasher;
import com.my.education.kafka_education.application.user.command.UserUpdateCommand;
import com.my.education.kafka_education.application.user.service.UserService;
import com.my.education.kafka_education.application.exeption.UserNotFoundException;
import com.my.education.kafka_education.domain.user.enumeration.UserRole;
import com.my.education.kafka_education.domain.user.model.User;
import com.my.education.kafka_education.domain.user.repository.UserRepository;

import java.util.List;
import java.util.UUID;

public class UsersServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final PasswordHasher passwordHasher;

    public UsersServiceImpl(final UserRepository userRepository,
                            final PasswordHasher passwordHasher) {
        this.userRepository = userRepository;
        this.passwordHasher = passwordHasher;
    }

    @Override
    public List<User> getAll() {
        return userRepository.findAll();
    }

    @Override
    public void update(final long id, final UserUpdateCommand entityUpdate) {
        userRepository.findById(id)
                .ifPresent(user -> {

                });
    }

    @Override
    public User createUser(final String email, final String password) {
        final String passwordHash = passwordHasher.hash(password);
        final User user = new User(email, passwordHash);
        user.setRole(UserRole.USER);
        return userRepository.save(user);
    }

    @Override
    public User findOrCreateGoogleUser(final String email, final String name) {
        return userRepository.findByEmail(email)
                .map(user -> {
                    if ((user.getName() == null || user.getName().isBlank()) && name != null && !name.isBlank()) {
                        user.setName(name);
                        return userRepository.save(user);
                    }
                    return user;
                })
                .orElseGet(() -> {
                    final String generatedPasswordHash = passwordHasher.hash(UUID.randomUUID().toString());
                    final User user = new User(email, generatedPasswordHash);
                    user.setRole(UserRole.USER);
                    user.setName(name);
                    return userRepository.save(user);
                });
    }

    @Override
    public User getByEmail(final String email) {
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new UserNotFoundException(email));
    }

}
