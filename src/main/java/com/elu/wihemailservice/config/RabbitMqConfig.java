package com.elu.wihemailservice.config;

import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.DirectExchange;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.rabbit.connection.ConnectionFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;


@Configuration
public class RabbitMqConfig {

    public static final String EXCHANGE = "auth-exchange";
    public static final String ROUTING_KEY = "auth.email";
    public static final String QUEUE = "email-queue";

    @Bean
    public DirectExchange directExchange() {
        return new DirectExchange(EXCHANGE);
    }

    @Bean
    public Queue queue() {
        return new Queue(QUEUE);
    }

    @Bean
    public Binding binding(DirectExchange directExchange, Queue queue) {
        return BindingBuilder.bind(queue).to(directExchange).with(ROUTING_KEY);
    }

    public static final String SUBSCRIPTION_EMAIL_QUEUE = "subscription-email-queue";
    public static final String SUBSCRIPTION_ROUTING_KEY = "subscription.email";

    @Bean
    public Queue subscriptionQueue() {
        return new Queue(SUBSCRIPTION_EMAIL_QUEUE);
    }

    @Bean
    public Binding subscriptionBinding(DirectExchange directExchange) {
        return BindingBuilder.bind(subscriptionQueue()).to(directExchange).with(SUBSCRIPTION_ROUTING_KEY);
    }


    public static final String PROJECT_INVITE_QUEUE = "project-invite-queue";
    public static final String PROJECT_INVITE_ROUTING_KEY = "project.invite";

    @Bean
    public Queue projectInviteQueue() {
        return new Queue(PROJECT_INVITE_QUEUE);
    }

    @Bean
    public Binding projectInviteBinding(DirectExchange directExchange) {
        return BindingBuilder.bind(projectInviteQueue()).to(directExchange).with(PROJECT_INVITE_ROUTING_KEY);
    }

//    // ✅ Add this Bean
//    @Bean
//    public MessageConverter jsonMessageConverter() {
//        return new Jackson2JsonMessageConverter();
//    }
//
//    // ✅ Register converter with RabbitTemplate
//    @Bean
//    public RabbitTemplate rabbitTemplate(ConnectionFactory connectionFactory) {
//        RabbitTemplate template = new RabbitTemplate(connectionFactory);
//        template.setMessageConverter(jsonMessageConverter());
//        return template;
//    }

}
