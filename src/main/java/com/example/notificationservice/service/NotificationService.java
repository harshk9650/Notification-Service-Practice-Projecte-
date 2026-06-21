package com.example.notificationservice.service;

import com.example.notificationservice.dto.NotificationRequest;
import com.example.notificationservice.dto.NotificationResponse;
import com.example.notificationservice.exception.UnsupportedNotificationTypeException;
import com.example.notificationservice.model.Notification;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.UUID;

/**
 * This is the heart of our microservice.
 * It handles the business logic: validating the type, building the notification
 * object, and simulating the send process.
 */
@Service
public class NotificationService {

    private static final Logger logger = LoggerFactory.getLogger(NotificationService.class);

    public NotificationResponse sendNotification(NotificationRequest request) {
        logger.info("Processing notification request for: {}", request.getRecipientEmail());

        // We only support EMAIL for now
        if (!request.getNotificationType().equalsIgnoreCase("EMAIL")) {
            throw new UnsupportedNotificationTypeException(request.getNotificationType());
        }

        // Build the notification object from the request
        Notification notification = Notification.builder()
                .id(UUID.randomUUID().toString())
                .recipientName(request.getRecipientName())
                .recipientEmail(request.getRecipientEmail())
                .subject(request.getSubject())
                .messageBody(request.getMessageBody())
                .notificationType(request.getNotificationType().toUpperCase())
                .status("SENT")
                .createdAt(LocalDateTime.now())
                .build();

        // Simulate sending the email (in a real app, you'd call an email provider here)
        simulateEmailSend(notification);

        logger.info("Notification [{}] sent successfully to {}", notification.getId(), notification.getRecipientEmail());

        return new NotificationResponse(
                notification.getId(),
                notification.getStatus(),
                notification.getRecipientEmail(),
                "Email notification sent successfully to " + notification.getRecipientEmail(),
                notification.getCreatedAt()
        );
    }

    /**
     * Pretends to send an email. In a real app, this would use something like
     * JavaMail, SendGrid, or AWS SES to actually deliver the email.
     */
    private void simulateEmailSend(Notification notification) {
        logger.info("--- Simulating Email Send ---");
        logger.info("To:      {}", notification.getRecipientEmail());
        logger.info("Name:    {}", notification.getRecipientName());
        logger.info("Subject: {}", notification.getSubject());
        logger.info("Body:    {}", notification.getMessageBody());
        logger.info("-----------------------------");

        // Simulate a slight processing delay (like a real network call)
        try {
            Thread.sleep(100);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            logger.warn("Email send simulation was interrupted");
        }
    }

}
