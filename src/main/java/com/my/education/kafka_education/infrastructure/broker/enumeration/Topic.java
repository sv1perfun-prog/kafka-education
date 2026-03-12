package com.my.education.kafka_education.infrastructure.broker.enumeration;


import lombok.Getter;
import lombok.RequiredArgsConstructor;

import java.util.Arrays;

@RequiredArgsConstructor
public enum Topic {

    POSTS("posts");

    @Getter
    private final String value;

    public static Topic getValue(final String value) {
        return Arrays.stream(values())
                .filter(topic -> topic.value.equals(value))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("topic not found"));
    }
}
