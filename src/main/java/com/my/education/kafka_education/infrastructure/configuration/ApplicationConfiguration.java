package com.my.education.kafka_education.infrastructure.configuration;

import com.my.education.kafka_education.application.auth.service.AuthService;
import com.my.education.kafka_education.application.auth.port.out.CredentialsAuthenticator;
import com.my.education.kafka_education.application.auth.port.out.PasswordHasher;
import com.my.education.kafka_education.application.auth.port.out.TokenService;
import com.my.education.kafka_education.application.auth.service.iml.AuthServiceImpl;
import com.my.education.kafka_education.application.broker.connector.MessageBrokerConnector;
import com.my.education.kafka_education.application.broker.service.MessageBrokerService;
import com.my.education.kafka_education.application.broker.service.impl.MessageBrokerServiceImpl;
import com.my.education.kafka_education.application.post.service.PostService;
import com.my.education.kafka_education.application.post.service.iml.PostServiceImpl;
import com.my.education.kafka_education.application.user.service.UserService;
import com.my.education.kafka_education.application.user.service.impl.UsersServiceImpl;
import com.my.education.kafka_education.domain.post.repository.PostRepository;
import com.my.education.kafka_education.domain.user.repository.UserRepository;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ApplicationConfiguration {

    @Bean
    public UserService userService(final UserRepository userRepository,
                                   final PasswordHasher passwordHasher) {
        return new UsersServiceImpl(userRepository, passwordHasher);
    }

    @Bean
    public AuthService authService(final UserService userService,
                                   final CredentialsAuthenticator credentialsAuthenticator,
                                   final TokenService tokenService) {
        return new AuthServiceImpl(userService, credentialsAuthenticator, tokenService);
    }

    @Bean
    public MessageBrokerService messageBrokerService(final MessageBrokerConnector connector) {
        return new MessageBrokerServiceImpl(connector);
    }

    @Bean
    public PostService postService(final PostRepository postRepository, final MessageBrokerService messageBrokerService) {
        return new PostServiceImpl(postRepository, messageBrokerService);
    }
}
