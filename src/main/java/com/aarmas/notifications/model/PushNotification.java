package com.aarmas.notifications.model;

import com.aarmas.notifications.api.ChannelType;
import com.aarmas.notifications.api.Notification;

import java.util.Map;

public record PushNotification(
        String deviceToken,
        String title,
        String body,
        Map<String, String> data,
        String providerHint
) implements Notification {

    public static PushNotification of(String token, String title, String body) {
        return new PushNotification(token, title, body, Map.of(), "");
    }

    public PushNotification withProvider(String provider) {
        return new PushNotification(deviceToken, title, body, data, provider);
    }

    @Override public ChannelType channel() { return ChannelType.PUSH; }
    @Override public String providerHint() { return providerHint == null ? "" : providerHint; }

}
