package com.example.kafkaapache.config;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.TopicBuilder;

public class TopicConfig {
    @Configuration
    public class KafkaTopicConfig {

        @Value("${spring.kafka.topic.name}")
        private String topicName;
        @Bean
        public NewTopic javaguidesTopic()
        {
            return TopicBuilder.name(topicName).build();
        }
        @Value("${spring.kafka.topic-json.name}")
        private String topicJsonName;
        @Bean
        public NewTopic javaJsonTopic()
        {
            return TopicBuilder.name(topicJsonName).build();
        }
    }

}
