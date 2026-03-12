package com.my.education.kafka_education.application.user.service;

import com.my.education.kafka_education.application.user.command.UserUpdateCommand;
import com.my.education.kafka_education.domain.user.model.User;

import java.util.List;

public interface UserService {
    List<User> getAll();

    void update(long id, UserUpdateCommand entityUpdate);

    User createUser(String email, String password);

    User findOrCreateGoogleUser(String email, String name);

    User getByEmail(String username);
}
