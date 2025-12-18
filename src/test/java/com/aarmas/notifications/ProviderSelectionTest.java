package com.aarmas.notifications;

import com.aarmas.notifications.api.NotificationClient;
import com.aarmas.notifications.core.provider.EmailProvider;
import com.aarmas.notifications.core.provider.PushProvider;
import com.aarmas.notifications.core.provider.SMSProvider;
import com.aarmas.notifications.model.EmailNotification;
import org.junit.jupiter.api.Test;

import static org.mockito.Mockito.*;

class ProviderSelectionTest {

    @Test
    void providerHint_overridesDefault() {
        EmailProvider sendgrid = mock(EmailProvider.class);
        when(sendgrid.name()).thenReturn("sendgrid");

        EmailProvider mailgun = mock(EmailProvider.class);
        when(mailgun.name()).thenReturn("mailgun");

        var client = getNotificationClient(sendgrid, mailgun);

        client.send(EmailNotification.of("a@b.com", "s", "b").withProvider("mailgun"));

        verify(mailgun, times(1)).send(any());
        verify(sendgrid, never()).send(any());
    }

    private static NotificationClient getNotificationClient(EmailProvider sendgrid, EmailProvider mailgun) {
        return NotificationClient.builder()
                .registerEmailProvider("sendgrid", sendgrid)
                .registerEmailProvider("mailgun", mailgun)
                .defaultEmailProvider("sendgrid")
                .registerSMSProvider("twilio", mock(SMSProvider.class))
                .defaultSMSProvider("twilio")
                .registerPushProvider("fcm", mock(PushProvider.class))
                .defaultPushProvider("fcm")
                .build();
    }
}