package com.aarmas.notifications.model;

import com.aarmas.notifications.api.ChannelType;
import com.aarmas.notifications.api.Notification;

public record SMSNotification(
        String phoneNumber,
        String body,
        String providerHint
) implements Notification {

    public static SMSNotification of(String phoneE164, String body) {
        return new SMSNotification(phoneE164, body, "");
    }

    public SMSNotification withProvider(String provider) {
        return new SMSNotification(phoneNumber, body, provider);
    }

    @Override public ChannelType channel() { return ChannelType.SMS; }
    @Override public String providerHint() { return providerHint == null ? "" : providerHint; }
}