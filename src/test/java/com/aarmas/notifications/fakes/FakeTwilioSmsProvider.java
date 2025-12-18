package com.aarmas.notifications.fakes;

import com.aarmas.notifications.api.ChannelType;
import com.aarmas.notifications.api.SendResult;
import com.aarmas.notifications.core.provider.SMSProvider;
import com.aarmas.notifications.model.SMSNotification;

import java.util.Map;
import java.util.UUID;

public final class FakeTwilioSmsProvider implements SMSProvider {

    private final String authToken;

    public FakeTwilioSmsProvider(String authToken) {
        this.authToken = authToken;
    }

    @Override
    public String name() {
        return "twilio";
    }

    @Override
    public SendResult send(SMSNotification n) {
        if (authToken == null || authToken.isBlank()) {
            return SendResult.failed(ChannelType.SMS, name(), "NO_AUTH_TOKEN", "Missing Twilio auth token", Map.of());
        }

        if (n.body() != null && n.body().length() > 160) {
            return SendResult.failed(ChannelType.SMS, name(), "BODY_TOO_LONG", "SMS body exceeds 160 chars", Map.of("length", n.body().length()));
        }

        return SendResult.sent(ChannelType.SMS, name(), UUID.randomUUID().toString(), Map.of("to", n.phoneNumber()));
    }

}