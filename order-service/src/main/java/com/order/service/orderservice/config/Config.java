package com.order.service.orderservice.config;

import org.springframework.amqp.core.*;
import org.springframework.amqp.rabbit.connection.ConnectionFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class Config {
    @Value("${rabbitmq.order-queue.name}")
    private String queue;
    @Value("${rabbitmq.email-queue.name}")
    private String emailQueue;
    @Value("${rabbitmq.exchange.name}")
    private String exchange;
    @Value("${rabbitmq.routing.key}")
    private String routingKey;
    @Value("${rabbitmq.email.routing.key}")
    private String emailRoutingKey;
    @Bean
    public Queue orderqueue()
    {
        return new Queue(queue);
    }
    @Bean
    public Queue emailqueue()
    {
        return new Queue(emailQueue);
    }
    @Bean
    public TopicExchange exchange()
    {

        return new TopicExchange(exchange);
    }
    @Bean
    public Binding binding()
    {
        return BindingBuilder.
                bind(orderqueue()).
                to(exchange()).
                with(routingKey);
    }
    @Bean
    public Binding emailBinding()
    {
        return BindingBuilder.
                bind(emailqueue()).
                to(exchange()).
                with(emailRoutingKey);
    }
    @Bean
    public MessageConverter converter()
    {
        return new Jackson2JsonMessageConverter();
    }
    @Bean
    public AmqpTemplate amqpTemplate(ConnectionFactory connectionFactory)
    {
        RabbitTemplate rabbitTemplate = new RabbitTemplate(connectionFactory);
        rabbitTemplate.setMessageConverter(converter());
        return rabbitTemplate;
    }

}
