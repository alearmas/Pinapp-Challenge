package com.aarmas.notifications.samples;

import com.aarmas.notifications.api.NotificationClient;
import com.aarmas.notifications.api.Status;
import com.aarmas.notifications.fakes.FakeTwilioSmsProvider;
import com.aarmas.notifications.model.SMSNotification;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

@DisplayName("SMS notification samples")
class SMSSampleTest {

    @Test
    @DisplayName("Send an SMS using the default provider")
    void sendSMS_defaultProvider() {
        var client = NotificationClient.builder()
                .registerSMSProvider("twilio", new FakeTwilioSmsProvider("TW-OK"))
                .defaultSMSProvider("twilio")
                .build();

        var sms = SMSNotification.of("+5491112345678", "Hola! Esto es un SMS de prueba.");
        var result = client.send(sms);

        assertEquals(Status.SENT, result.status());
        assertEquals("twilio", result.provider());
    }

    @Test
    @DisplayName("Fail when SMS body exceeds provider limit")
    void failSMS_whenBodyTooLong() {
        var client = NotificationClient.builder()
                .registerSMSProvider("twilio", new FakeTwilioSmsProvider("TW-OK"))
                .defaultSMSProvider("twilio")
                .build();

        var longBody = "X".repeat(161);
        var sms = SMSNotification.of("+5491112345678", longBody);

        var result = client.send(sms);

        assertEquals(Status.FAILED, result.status());
        assertEquals("BODY_TOO_LONG", result.errorCode());
    }
}
