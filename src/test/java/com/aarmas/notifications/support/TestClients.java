package com.aarmas.notifications.support;

import com.aarmas.notifications.api.NotificationClient;
import com.aarmas.notifications.core.provider.EmailProvider;
import com.aarmas.notifications.core.provider.PushProvider;
import com.aarmas.notifications.core.provider.SMSProvider;

import static org.mockito.Mockito.mock;

public final class TestClients {
    private TestClients() {}

    public static NotificationClient emailOnly(EmailProvider emailProvider) {
        return NotificationClient.builder()
                .registerEmailProvider("sendgrid", emailProvider)
                .defaultEmailProvider("sendgrid")
                .registerSMSProvider("twilio", mock(SMSProvider.class))
                .defaultSMSProvider("twilio")
                .registerPushProvider("fcm", mock(PushProvider.class))
                .defaultPushProvider("fcm")
                .build();
    }
}