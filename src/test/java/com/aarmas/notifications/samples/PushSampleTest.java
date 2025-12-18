package com.aarmas.notifications.samples;

import com.aarmas.notifications.api.NotificationClient;
import com.aarmas.notifications.api.Status;
import com.aarmas.notifications.fakes.FakeFcmPushProvider;
import com.aarmas.notifications.fakes.FakeSendGridEmailProvider;
import com.aarmas.notifications.model.PushNotification;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;

@DisplayName("Push notification samples")
class PushSampleTest {

    @Test
    @DisplayName("Send a push notification with data using the default provider")
    void sendPush_defaultProvider_withData() {
        var client = NotificationClient.builder()
                .registerPushProvider("fcm", new FakeFcmPushProvider("FCM-OK"))
                .defaultPushProvider("fcm")
                .build();

        var push = new PushNotification(
                "token_123",
                "Nuevo mensaje",
                "Tenés una notificación pendiente.",
                Map.of("screen", "inbox", "priority", "high"),
                ""
        );

        var result = client.send(push);

        assertEquals(Status.SENT, result.status());
        assertEquals("fcm", result.provider());
    }

    @Test
    @DisplayName("Fail when device token is expired")
    void failPush_whenTokenExpired() {
        var client = NotificationClient.builder()
                .registerPushProvider("fcm", new FakeFcmPushProvider("FCM-OK"))
                .defaultPushProvider("fcm")
                .build();

        var push = PushNotification.of("expired_token_999", "Hola", "Token vencido");
        var result = client.send(push);

        assertEquals(Status.FAILED, result.status());
        assertEquals("TOKEN_EXPIRED", result.errorCode());
    }
}
