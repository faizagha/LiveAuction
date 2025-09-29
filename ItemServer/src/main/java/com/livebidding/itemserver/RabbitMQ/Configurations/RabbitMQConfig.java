package com.livebidding.itemserver.RabbitMQ.Configurations;

import org.springframework.amqp.core.*;
import org.springframework.amqp.support.converter.DefaultJackson2JavaTypeMapper;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

// --- CONFIGURATION ---
@Configuration
public class RabbitMQConfig {
    public static final String RESOURCE_EVENTS_EXCHANGE = "resource-events-exchange";
    public static final String ITEM_CREATED_ROUTING_KEY = "item.created.key";
    @Bean public TopicExchange resourceEventsExchange() { return new TopicExchange(RESOURCE_EVENTS_EXCHANGE); }

    public static final String IDENTITY_EVENTS_EXCHANGE = "identity-events-exchange";
    public static final String ROLE_UPDATED_QUEUE_ITEM = "item-server.role-updated.queue";
    public static final String ROLE_UPDATED_ROUTING_KEY = "identity.role.updated";

    @Bean public TopicExchange identityEventsExchange() { return new TopicExchange(IDENTITY_EVENTS_EXCHANGE); }
    @Bean public Queue roleUpdatedQueue() { return new Queue(ROLE_UPDATED_QUEUE_ITEM); }
    @Bean public Binding roleUpdatedBinding(Queue roleUpdatedQueue, TopicExchange identityEventsExchange) { return BindingBuilder.bind(roleUpdatedQueue).to(identityEventsExchange).with(ROLE_UPDATED_ROUTING_KEY); }
    @Bean
    public MessageConverter messageConverter() {
        Jackson2JsonMessageConverter messageConverter = new Jackson2JsonMessageConverter();

        // This is the modern, secure way to configure trusted packages.
        DefaultJackson2JavaTypeMapper typeMapper = new DefaultJackson2JavaTypeMapper();
        typeMapper.setTrustedPackages("com.livebidding.shared.DTOs");

        messageConverter.setJavaTypeMapper(typeMapper);
        return messageConverter;
    }
}