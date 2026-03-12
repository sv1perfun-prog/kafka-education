package com.my.education.kafka_education.infrastructure.broker.connector;

import com.my.education.kafka_education.application.broker.connector.MessageBrokerConnector;
import com.my.education.kafka_education.infrastructure.broker.enumeration.Topic;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import java.time.Instant;

@Slf4j
@Service
@RequiredArgsConstructor
public class KafkaConnector implements MessageBrokerConnector {

    private final KafkaTemplate<String, String> producer;

    @Override
    public void sendPostMessage(final String message) {
        final String topic = Topic.POSTS.getValue();
        producer.send(topic, message);
        log.info("Message '{}' sent to topic: {}. Time: {}", message, topic, Instant.now());
    }
}
