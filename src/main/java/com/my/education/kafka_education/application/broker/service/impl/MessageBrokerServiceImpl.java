package com.my.education.kafka_education.application.broker.service.impl;

import com.my.education.kafka_education.application.broker.connector.MessageBrokerConnector;
import com.my.education.kafka_education.application.broker.service.MessageBrokerService;

public class MessageBrokerServiceImpl implements MessageBrokerService {

    private final MessageBrokerConnector connector;

    public MessageBrokerServiceImpl(MessageBrokerConnector connector) {
        this.connector = connector;
    }

    @Override
    public void sendMessage(final String message) {
        connector.sendPostMessage(message);
    }
}
