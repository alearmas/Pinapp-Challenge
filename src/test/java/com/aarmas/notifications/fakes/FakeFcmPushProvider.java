package com.aarmas.notifications.fakes;

import com.aarmas.notifications.api.ChannelType;
import com.aarmas.notifications.api.SendResult;
import com.aarmas.notifications.core.provider.PushProvider;
import com.aarmas.notifications.model.PushNotification;

import java.util.Map;
import java.util.UUID;

public final class FakeFcmPushProvider implements PushProvider {

    private final String serverKey;

    public FakeFcmPushProvider(String serverKey) {
        this.serverKey = serverKey;
    }

    @Override
    public String name() {
        return "fcm";
    }

    @Override
    public SendResult send(PushNotification n) {
        if (serverKey == null || serverKey.isBlank()) {
            return SendResult.failed(ChannelType.PUSH, name(), "NO_SERVER_KEY", "Missing FCM server key", Map.of());
        }

        if (n.deviceToken() != null && n.deviceToken().startsWith("expired_")) {
            return SendResult.failed(ChannelType.PUSH, name(), "TOKEN_EXPIRED", "Device token expired", Map.of("token", n.deviceToken()));
        }

        return SendResult.sent(ChannelType.PUSH, name(), UUID.randomUUID().toString(), Map.of("token", n.deviceToken()));
    }

}
