package com.elu.wihemailservice.consumer;

import com.elu.wihemailservice.config.RabbitMqConfig;
import com.elu.wihemailservice.service.EmailService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

@Service
public class SubscriptionEmailConsumer {

    private static final Logger logger = LoggerFactory.getLogger(SubscriptionEmailConsumer.class);
    private final EmailService emailService;

    public SubscriptionEmailConsumer(EmailService emailService) {
        this.emailService = emailService;
    }

    @RabbitListener(queues = RabbitMqConfig.SUBSCRIPTION_EMAIL_QUEUE)
    public void consumeSubscriptionEmail(String message) {
        logger.info("Received subscription email message: {}", message);

        // message format can be something like: email+amount+transactionId
        String[] parts = message.split("\\+");
        String email = parts[0];
        String amount = parts[1];
        String transactionId = parts[2];

        emailService.sendSubscriptionConfirmation(email, amount, transactionId);
    }
}