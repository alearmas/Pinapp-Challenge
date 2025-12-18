package com.aarmas.notifications.fakes;

import com.aarmas.notifications.api.ChannelType;
import com.aarmas.notifications.api.SendResult;
import com.aarmas.notifications.core.provider.EmailProvider;
import com.aarmas.notifications.model.EmailNotification;

import java.util.Map;
import java.util.UUID;

public final class FakeSendGridEmailProvider implements EmailProvider {
    private final String apiKey;

    public FakeSendGridEmailProvider(String apiKey) { this.apiKey = apiKey; }

    @Override public String name() { return "sendgrid"; }

    @Override
    public SendResult send(EmailNotification n) {
        if (apiKey == null || apiKey.isBlank()) {
            return SendResult.failed(ChannelType.EMAIL, name(), "NO_API_KEY", "Missing SendGrid API key", Map.of());
        }
        return SendResult.sent(ChannelType.EMAIL, name(), UUID.randomUUID().toString(), Map.of("to", n.to()));
    }
}
