package com.example.notificationservice.exception;

/**
 * Thrown when a notification cannot be processed because the
 * notification type is not supported (e.g. someone sends "SMS"
 * but we only support "EMAIL").
 */
public class UnsupportedNotificationTypeException extends RuntimeException {

    public UnsupportedNotificationTypeException(String notificationType) {
        super("Notification type '" + notificationType + "' is not supported. Only EMAIL is supported.");
    }

}
