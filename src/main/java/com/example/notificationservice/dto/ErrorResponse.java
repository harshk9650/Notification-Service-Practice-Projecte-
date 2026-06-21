package com.example.notificationservice.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Used to send a consistent error structure back to the client
 * whenever something goes wrong.
 */
@Getter
@AllArgsConstructor
public class ErrorResponse {

    private int statusCode;
    private String error;
    private List<String> details;    // Can hold multiple validation errors
    private LocalDateTime timestamp;

}
