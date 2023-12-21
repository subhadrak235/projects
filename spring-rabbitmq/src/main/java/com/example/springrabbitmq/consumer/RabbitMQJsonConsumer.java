package com.example.springrabbitmq.consumer;

import com.example.springrabbitmq.dto.User;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

@Service
public class RabbitMQJsonConsumer {
        private static final Logger LOGGER = LoggerFactory.getLogger(com.example.springrabbitmq.consumer.RabbitMQJsonConsumer.class);

        @RabbitListener(queues = {"${rabbitmq.json-queue.name}"})
        public void consume(User user)
        {
            LOGGER.info(String.format("Json Received Message -> %s",user.toString()));
        }
}
