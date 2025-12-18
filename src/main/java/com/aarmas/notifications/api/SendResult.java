package com.aarmas.notifications.api;

import java.time.Instant;
import java.util.Map;

public record SendResult(
        Status status,
        ChannelType channelType,
        String provider,
        String messageId,
        String errorCode,
        String errorMessage,
        Instant timestamp,
        Map<String, Object> details
) {
    public static SendResult sent(ChannelType channelType, String provider, String messageId, Map<String, Object> details) {
        return new SendResult(Status.SENT, channelType, provider, messageId, null, null, Instant.now(), details);
    }

    public static SendResult failed(ChannelType channelType, String provider, String errorCode, String errorMessage, Map<String, Object> details) {
        return new SendResult(Status.FAILED, channelType, provider, null, errorCode, errorMessage, Instant.now(), details);
    }

    public static SendResult rejected(ChannelType channelType, String provider, String errorCode, String errorMessage) {
        return new SendResult(Status.REJECTED, channelType, provider, null, errorCode, errorMessage, Instant.now(), Map.of());
    }
}
