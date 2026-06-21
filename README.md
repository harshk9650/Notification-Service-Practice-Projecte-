# Notification Service Microservice

A beginner-friendly Spring Boot microservice that demonstrates core concepts:
REST APIs, service layers, DTOs, logging, and exception handling.

---

## Project Structure

```
notification-service/
├── pom.xml
└── src/
    └── main/
        ├── java/com/example/notificationservice/
        │   ├── NotificationServiceApplication.java   ← App entry point
        │   ├── controller/
        │   │   └── NotificationController.java       ← Handles HTTP requests
        │   ├── service/
        │   │   └── NotificationService.java          ← Business logic lives here
        │   ├── dto/
        │   │   ├── NotificationRequest.java          ← What the client sends us
        │   │   ├── NotificationResponse.java         ← What we send back
        │   │   └── ErrorResponse.java                ← Sent on errors
        │   ├── model/
        │   │   └── Notification.java                 ← Internal data object
        │   └── exception/
        │       ├── GlobalExceptionHandler.java       ← Catches all exceptions
        │       └── UnsupportedNotificationTypeException.java
        └── resources/
            └── application.properties
```

---

## How to Run

**Prerequisites:** Java 17+, Maven 3.6+

```bash
# Clone or download the project, then:
cd notification-service
mvn spring-boot:run
```

The service starts on **http://localhost:8080**

---

## API Endpoints

### 1. Send a Notification
**POST** `/api/notifications/send`

#### Request Body
```json
{
  "recipientName": "Ravi Kumar",
  "recipientEmail": "ravi.kumar@example.com",
  "subject": "Welcome to Our Platform!",
  "messageBody": "Hi Ravi, thanks for signing up. We're excited to have you.",
  "notificationType": "EMAIL"
}
```

#### Success Response — `201 Created`
```json
{
  "notificationId": "a3f5c2d1-4b6e-4e8f-9c2a-1b3d5e7f9012",
  "status": "SENT",
  "recipientEmail": "ravi.kumar@example.com",
  "message": "Email notification sent successfully to ravi.kumar@example.com",
  "sentAt": "2024-01-15T10:30:45.123"
}
```

---

### 2. Health Check
**GET** `/api/notifications/health`

#### Response — `200 OK`
```
Notification Service is up and running!
```

---

## Error Scenarios

### Validation Error — `400 Bad Request`
Triggered when required fields are missing or invalid.

**Request (missing subject):**
```json
{
  "recipientName": "Ravi Kumar",
  "recipientEmail": "not-a-valid-email",
  "subject": "",
  "messageBody": "Hello!"
}
```

**Response:**
```json
{
  "statusCode": 400,
  "error": "Validation Failed",
  "details": [
    "subject: Subject cannot be empty",
    "recipientEmail: Please provide a valid email address"
  ],
  "timestamp": "2024-01-15T10:31:00.456"
}
```

---

### Unsupported Notification Type — `400 Bad Request`
```json
{
  "recipientName": "Ravi Kumar",
  "recipientEmail": "ravi@example.com",
  "subject": "Test",
  "messageBody": "Hello",
  "notificationType": "SMS"
}
```

**Response:**
```json
{
  "statusCode": 400,
  "error": "Notification type 'SMS' is not supported. Only EMAIL is supported.",
  "details": [],
  "timestamp": "2024-01-15T10:32:00.789"
}
```

---

## Sample cURL Commands

```bash
# Send a notification
curl -X POST http://localhost:8080/api/notifications/send \
  -H "Content-Type: application/json" \
  -d '{
    "recipientName": "Priya Sharma",
    "recipientEmail": "priya@example.com",
    "subject": "Your Order is Confirmed",
    "messageBody": "Hi Priya, your order #1234 has been confirmed!",
    "notificationType": "EMAIL"
  }'

# Health check
curl http://localhost:8080/api/notifications/health
```

---

## Step-by-Step Code Explanation

### 1. `NotificationServiceApplication.java` — The Starting Point
This is where the app boots up. The `@SpringBootApplication` annotation does
three things at once: enables component scanning, auto-configuration, and marks
this as a configuration class. You never really need to touch this file.

---

### 2. DTOs (Data Transfer Objects)

**What's a DTO?**
A DTO is just a simple object used to carry data between layers. We use them
to separate what the outside world sees from our internal data model.

- `NotificationRequest` — Maps the incoming JSON to a Java object. Annotations
  like `@NotBlank` and `@Email` validate the data automatically.
- `NotificationResponse` — The clean response we send back after processing.
- `ErrorResponse` — A consistent format for any error that occurs.

---

### 3. `Notification.java` — The Model
This is our internal representation of a notification. Notice it's different
from the DTOs — it has extra fields like `id`, `status`, and `createdAt` that
the client doesn't send us; we generate those ourselves.

We use Lombok's `@Builder` so we can write clean code like:
```java
Notification.builder().id("123").recipientEmail("test@test.com").build();
```
instead of calling a bunch of setters.

---

### 4. `NotificationController.java` — The Doorman
The controller's only job is to:
1. Receive the HTTP request
2. Hand it off to the service
3. Return the HTTP response

Notice it doesn't contain any business logic. That belongs in the service.

`@Valid` on the method parameter tells Spring to run the validation rules
defined in `NotificationRequest` before the method body even executes.

---

### 5. `NotificationService.java` — Where the Work Happens
This is the brain of the app. It:
- Checks if the notification type is supported
- Builds the `Notification` object
- Calls the simulated email sender
- Returns a response

The `simulateEmailSend()` method is where a real integration (SendGrid, AWS SES,
JavaMail) would go. For learning, we just log the details and sleep briefly.

---

### 6. `GlobalExceptionHandler.java` — The Safety Net
Without this, Spring would return ugly, hard-to-understand error responses.

`@RestControllerAdvice` means this class intercepts exceptions thrown from any
controller. We have three handlers:

| Exception | HTTP Status | When it fires |
|-----------|-------------|---------------|
| `MethodArgumentNotValidException` | 400 | Validation annotations fail |
| `UnsupportedNotificationTypeException` | 400 | SMS/push types requested |
| `Exception` (catch-all) | 500 | Anything unexpected |

---

### 7. Logging with SLF4J
We log at different levels depending on severity:

```java
logger.info(...)  // Normal flow — "Processing request for x@email.com"
logger.warn(...)  // Something unusual but handled — "Validation failed"
logger.error(...) // Unexpected problem — "Something went wrong"
```

All log output appears in the terminal when you run the app.

---

## Key Spring Boot Concepts in This Project

| Concept | Annotation | Where Used |
|---------|-----------|------------|
| REST Controller | `@RestController` | Controller |
| Dependency Injection | `@Service`, constructor | Service into Controller |
| Request Mapping | `@PostMapping`, `@GetMapping` | Controller methods |
| Request Body | `@RequestBody` | Controller params |
| Validation | `@Valid`, `@NotBlank`, `@Email` | DTO + Controller |
| Global Error Handling | `@RestControllerAdvice` | GlobalExceptionHandler |

---

## Next Steps to Extend This Project

- Add a database (H2 in-memory or PostgreSQL) to store sent notifications
- Add a `GET /api/notifications/{id}` endpoint to look up past notifications
- Add support for SMS using Twilio
- Add authentication using Spring Security
- Write unit tests with JUnit 5 and Mockito
