package com.aarmas.notifications.core.channel;

import com.aarmas.notifications.api.ChannelType;
import com.aarmas.notifications.api.SendResult;
import com.aarmas.notifications.core.provider.EmailProvider;
import com.aarmas.notifications.core.provider.ProviderRegistry;
import com.aarmas.notifications.core.provider.ProviderSelector;
import com.aarmas.notifications.model.EmailNotification;

public final class EmailChannel implements Channel<EmailNotification> {
    private final ProviderRegistry registry;
    private final ProviderSelector selector;

    public EmailChannel(ProviderRegistry registry, ProviderSelector selector) {
        this.registry = registry;
        this.selector = selector;
    }

    @Override
    public SendResult send(EmailNotification n) {
        String providerName = selector.resolveProviderName(ChannelType.EMAIL, n.providerHint());
        EmailProvider provider = registry.get(ChannelType.EMAIL, providerName, EmailProvider.class);
        return provider.send(n);
    }
}
