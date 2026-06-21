package com.example.notificationservice.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

/**
 * This is what the client sends us in the request body.
 * We use validation annotations to make sure the data is correct
 * before we even start processing it.
 */
@Getter
@Setter
public class NotificationRequest {

    @NotBlank(message = "Recipient name cannot be empty")
    private String recipientName;

    @NotBlank(message = "Email address cannot be empty")
    @Email(message = "Please provide a valid email address")
    private String recipientEmail;

    @NotBlank(message = "Subject cannot be empty")
    private String subject;

    @NotBlank(message = "Message body cannot be empty")
    private String messageBody;

    // The type of notification - default is EMAIL
    private String notificationType = "EMAIL";

}
