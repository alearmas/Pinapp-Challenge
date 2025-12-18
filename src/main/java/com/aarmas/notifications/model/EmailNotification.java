package com.aarmas.notifications.model;

import com.aarmas.notifications.api.ChannelType;
import com.aarmas.notifications.api.Notification;

import java.util.List;

public record EmailNotification(
        String to,
        String subject,
        String body,
        String providerHint,
        List<String> cc,
        List<String> bcc
) implements Notification {

    public static EmailNotification of(String to, String subject, String body) {
        return new EmailNotification(to, subject, body, "", List.of(), List.of());
    }

    public EmailNotification withProvider(String provider) {
        return new EmailNotification(to, subject, body, provider, cc, bcc);
    }

    @Override public ChannelType channel() { return ChannelType.EMAIL; }
    @Override public String providerHint() { return providerHint == null ? "" : providerHint; }
}

