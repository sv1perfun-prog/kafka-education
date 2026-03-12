package com.my.education.kafka_education.application.broker.connector;

public interface MessageBrokerConnector {

    void sendPostMessage(String message);
}
