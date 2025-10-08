package com.elu.wihemailservice.consumer;

import com.elu.wihemailservice.config.RabbitMqConfig;
import com.elu.wihemailservice.dto.RabbitMqRequestDto;
import com.elu.wihemailservice.service.EmailService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class OtpConsumer {
    private final EmailService emailService;

    public OtpConsumer(EmailService emailService) {
        this.emailService = emailService;
    }

    @RabbitListener(queues = RabbitMqConfig.QUEUE)
    public void consumeMessage(String message) {

        Logger logger = LoggerFactory.getLogger(OtpConsumer.class);
        logger.info("Receive message from queue: " + message);

        String[] parts = message.split("\\+");

        String email = parts[0];
        String otp = parts[1];

        System.out.println("THIS IS INSIED THE OTP CONSUMER ");
        System.out.println("email: " + email);
        System.out.println("otp: " + otp);
        emailService.sentOtpEmail(email, otp);

        // here integrate with JavaMailSender or any SMTP service
    }
}
