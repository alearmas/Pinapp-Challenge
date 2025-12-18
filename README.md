# pinapp-challenge-notifications

Framework-agnostic Java library for sending notifications through multiple channels (**Email**, **SMS**, **Push Notifications**).

This project focuses on **architecture, extensibility and clean design**, not on real **HTTP** integrations. All providers are simulated or mocked to keep the attention on software design.

---

## Key Characteristics

- Pure Java library (no framework dependency)
- Java 21+
- Code-only configuration (no **YAML** / properties files)
- Extensible architecture (Open/Closed principle)
- Unified **API** for multiple notification channels
- Sync, async and batch sending
- Strong validation and error handling
- Fully unit-tested
- Examples provided as executable tests

---

## Requirements

- Java 21 or higher
- Maven 3.9+

---

## Installation

### Maven

```xml
<dependency>
    <groupId>com.aarmas</groupId>
    <artifactId>pinapp-challenge-notifications</artifactId>
    <version>1.0.0-**SNAPSHOT**</version>
</dependency>
```

### Gradle

```
implementation("com.aarmas:pinapp-challenge-notifications:1.0.0-**SNAPSHOT**")
```

### Quick Start

```
var client = NotificationClient.builder()
    .registerEmailProvider(*sendgrid*, new FakeSendGridEmailProvider(*SG-**KEY***))
    .defaultEmailProvider(*sendgrid*)

    .registerSMSProvider(*twilio*, new FakeTwilioSmsProvider(*TW-**KEY***))
    .defaultSMSProvider(*twilio*)

    .registerPushProvider(*fcm*, new FakeFcmPushProvider(***FCM**-**KEY***))
    .defaultPushProvider(*fcm*)

    .build();

var email = EmailNotification.of(
    *[user@mail.com](mailto:user@mail.com)*,
    *Welcome*,
    *Thanks for joining!*
);

SendResult result = client.send(email);
```

### Core Concepts

- Notification
- Represents a channel-specific message payload (Email, SMS, Push). Each notification declares its channel type and may optionally specify a provider hint. Channel
- Strategy responsible for routing a notification to the correct provider (e.g. EmailChannel, SMSChannel, PushChannel). Provider
- Abstraction over a third-party delivery service (SendGrid, Twilio,FCM, etc.). Providers are registered and selected at runtime. Provider Selection
- One default provider per channel
- Optional per-notification override via providerHint

### Validation

Notifications are validated before delivery. Invalid notifications fail fast. Result

Every send operation returns a SendResult describing:

    status (**SENT** / **FAILED** / **REJECTED**)

    provider used

    error code and message (if any)

### Supported Channels

Channel	Status
Email	Required
SMS	Required
Push Notifications	Required
Slack	Not implemented (designed for extension)
Configuration (Java-only)

No external configuration files are used. All configuration is done via code:

```
NotificationClient.builder()
    .registerEmailProvider(*sendgrid*, emailProvider)
    .defaultEmailProvider(*sendgrid*)
    .build();
```

This makes the library usable in any Java project, with or without frameworks. ### Error Handling

The library distinguishes between different error categories: 

### Validation Errors

    Invalid email address

    Invalid phone number (non E.**164**)

    Missing required fields

➡ Throws ValidationException ### Delivery Errors

    Provider failures

    Retry exhaustion (if enabled)

➡ Throws DeliveryException or returns a **FAILED** SendResult ### Configuration Errors

    Missing default provider

    Unknown provider name

➡ Throws ConfigurationException Async and Batch Operations

client.sendAsync(notification);

client.sendBatch(List.of(n1, n2, n3));

client.sendBatchAsync(List.of(n1, n2, n3));

Async operations use CompletableFuture. Extensibility Adding a New Provider (Email example)

    Implement the provider interface:

public final class MailgunEmailProvider implements EmailProvider {
    ...
}

    Register it:

client.registerEmailProvider(*mailgun*, new MailgunEmailProvider(...));

No existing code needs to be modified. Adding a New Channel (e.g. Slack)

High-level steps:

    Create SlackNotification implements Notification

    Create SlackProvider

    Create SlackChannel

    Extend the client routing logic

The current architecture is designed to support this without breaking existing behavior. Testing

    Unit tests use Mockito and fake providers

    No real **HTTP** calls are performed

    Tests validate:

        provider selection

        validation

        batch and async behavior

        error scenarios

Samples as Tests

Usage samples are provided as executable JUnit tests:

    EmailSampleTest

    SmsSampleTest

    PushSampleTest

Run all tests and samples:

```
mvn test
```

### Docker

Docker is provided to allow quick evaluation without local Java/Maven setup. 

Build (runs tests)

```
docker build -t pinapp-notifications .
```

Run

```
docker run --rm pinapp-notifications
```

The container confirms that the library was built and tested successfully. ### Security Considerations

    Credentials should never be hardcoded

    Providers receive credentials via constructors

    Consuming applications should load secrets from environment variables

    Secrets must not be logged

Project Status & Roadmap

Unified notification **API**

Email / **SMS** / Push channels

Code-only configuration

Validation & error handling

Async & batch support

Unit tests & samples

Retry strategies with backoff

Message templates

Pub/Sub notification status events

    Slack channel implementation

AI Usage

This project was developed with the assistance of AI tools.

Details about how AI was used, decisions made manually, and limitations are documented in AI_PROCESS.md. 

## Author

### Alejandro Armas