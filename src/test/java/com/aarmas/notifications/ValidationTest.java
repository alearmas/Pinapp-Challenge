package com.aarmas.notifications;

import com.aarmas.notifications.api.NotificationClient;
import com.aarmas.notifications.core.provider.EmailProvider;
import com.aarmas.notifications.core.provider.PushProvider;
import com.aarmas.notifications.core.provider.SMSProvider;
import com.aarmas.notifications.error.ValidationException;
import com.aarmas.notifications.model.EmailNotification;
import com.aarmas.notifications.model.PushNotification;
import com.aarmas.notifications.model.SMSNotification;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.mock;

class ValidationTest {

    @Test
    void invalidEmail_throwsValidationException() {
        var client = getNotificationClient();

        assertThrows(ValidationException.class,
                () -> client.send(EmailNotification.of("not-an-email", "x", "y")));
    }

    @Test
    void invalidPhone_throwsValidationException() {
        var client = getNotificationClient();

        assertThrows(ValidationException.class,
                () -> client.send(SMSNotification.of("112233", "hola")));
    }

    @Test
    void invalidPush_throwsValidationException() {
        var client = getNotificationClient();

        assertThrows(ValidationException.class,
                () -> client.send(PushNotification.of("", "t", "b")));
    }

    private static NotificationClient getNotificationClient() {
        return NotificationClient.builder()
                .registerEmailProvider("sendgrid", mock(EmailProvider.class))
                .defaultEmailProvider("sendgrid")
                .registerSMSProvider("twilio", mock(SMSProvider.class))
                .defaultSMSProvider("twilio")
                .registerPushProvider("fcm", mock(PushProvider.class))
                .defaultPushProvider("fcm")
                .build();
    }
}