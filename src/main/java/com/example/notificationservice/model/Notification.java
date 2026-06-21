package com.example.notificationservice.model;

import lombok.Builder;
import lombok.Getter;

import java.time.LocalDateTime;

/**
 * Represents a notification in our system.
 * In a real app, this would typically be a JPA entity saved to a database.
 * For this example, we're just using it as a plain object.
 */
@Getter
@Builder
public class Notification {

    private String id;
    private String recipientName;
    private String recipientEmail;
    private String subject;
    private String messageBody;
    private String notificationType;
    private String status;
    private LocalDateTime createdAt;

}
