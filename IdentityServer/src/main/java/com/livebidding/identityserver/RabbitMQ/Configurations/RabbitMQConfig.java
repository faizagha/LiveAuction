package com.livebidding.identityserver.RabbitMQ.Configurations;

import org.springframework.amqp.core.*;
import org.springframework.amqp.support.converter.DefaultJackson2JavaTypeMapper;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

// --- CONFIGURATION ---
@Configuration
public class RabbitMQConfig {
    // --- CONFIG FOR CONSUMING RESOURCE EVENTS ---
    public static final String RESOURCE_EVENTS_EXCHANGE = "resource-events-exchange";
    public static final String ITEM_CREATED_QUEUE = "identity-server.item-created.queue";
    public static final String AUCTION_CREATED_QUEUE = "identity-server.auction-created.queue";
    public static final String ITEM_CREATED_ROUTING_KEY = "item.created.key";
    public static final String AUCTION_CREATED_ROUTING_KEY = "auction.created.key";

    @Bean public TopicExchange resourceEventsExchange() { return new TopicExchange(RESOURCE_EVENTS_EXCHANGE); }
    @Bean public Queue itemCreatedQueue() { return new Queue(ITEM_CREATED_QUEUE); }
    @Bean public Queue auctionCreatedQueue() { return new Queue(AUCTION_CREATED_QUEUE); }
    @Bean public Binding itemCreatedBinding(Queue itemCreatedQueue, TopicExchange resourceEventsExchange) { return BindingBuilder.bind(itemCreatedQueue).to(resourceEventsExchange).with(ITEM_CREATED_ROUTING_KEY); }
    @Bean public Binding auctionCreatedBinding(Queue auctionCreatedQueue, TopicExchange resourceEventsExchange) { return BindingBuilder.bind(auctionCreatedQueue).to(resourceEventsExchange).with(AUCTION_CREATED_ROUTING_KEY); }

    // --- CONFIG FOR PRODUCING IDENTITY EVENTS ---
    public static final String IDENTITY_EVENTS_EXCHANGE = "identity-events-exchange";
    public static final String ROLE_UPDATED_ROUTING_KEY = "identity.role.updated";
    @Bean public TopicExchange identityEventsExchange() { return new TopicExchange(IDENTITY_EVENTS_EXCHANGE); }
    /**
     * This bean tells Spring AMQP how to serialize and deserialize messages.
     * We're using a JSON converter, which is the modern standard.
     */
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