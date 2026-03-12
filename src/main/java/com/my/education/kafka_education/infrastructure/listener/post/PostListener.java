package com.my.education.kafka_education.infrastructure.listener.post;

import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class PostListener {


    @KafkaListener(
            topics = "posts",
            groupId = "kafka_education",
            properties = "spring.kafka.consumer.auto-offset-reset=earliest")
    public void savePost(final ConsumerRecord<String, String> record) {
        System.out.println("WORK ----------->");
        System.out.println(record.toString());
    }
}
