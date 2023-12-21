package com.email.service.emailservice.consumer;

import com.email.service.emailservice.dto.OrderEvent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

@Service
public class OrderConsumer {
    private Logger LOGGER = LoggerFactory.getLogger(OrderConsumer.class);
    @RabbitListener(queues = "${rabbitmq.email-queue.name}")
    public void consume(OrderEvent event)
    {
        LOGGER.info(String.format("Order event received in email Service => %s",event.toString()));
    }
}
