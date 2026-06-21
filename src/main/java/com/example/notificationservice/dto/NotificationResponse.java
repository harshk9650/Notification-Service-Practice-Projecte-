package com.example.notificationservice.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.time.LocalDateTime;

/**
 * This is what we send back to the client after processing their request.
 * We tell them if it was successful and give them a tracking ID.
 */
@Getter
@AllArgsConstructor
public class NotificationResponse {

    private String notificationId;
    private String status;           // "SENT" or "FAILED"
    private String recipientEmail;
    private String message;          // A human-readable result message
    private LocalDateTime sentAt;

}
