package com.elu.wihemailservice.consumer;


import com.elu.wihemailservice.config.RabbitMqConfig;
import com.elu.wihemailservice.service.EmailService;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

@Service
public class ProjectInviteConsumer {
    private final EmailService emailService;

    public ProjectInviteConsumer(EmailService emailService) {
        this.emailService = emailService;
    }

    @RabbitListener(queues = RabbitMqConfig.PROJECT_INVITE_QUEUE)
    public void consumeProjectInvite(String message) {
        System.out.println("📨 Received project invite message: " + message);

        // You can send the message as "email+projectName+inviterName"
        String[] parts = message.split("\\+");
        String emailTo = parts[0];
        String emailFrom = parts[1];
        String organisationName = parts[2];

        emailService.sendInviteEmail(emailTo, emailFrom,  organisationName);
    }
}
