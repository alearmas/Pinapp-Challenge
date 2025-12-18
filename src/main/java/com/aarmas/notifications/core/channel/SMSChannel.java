package com.aarmas.notifications.core.channel;

import com.aarmas.notifications.api.ChannelType;
import com.aarmas.notifications.api.SendResult;
import com.aarmas.notifications.core.provider.ProviderRegistry;
import com.aarmas.notifications.core.provider.ProviderSelector;
import com.aarmas.notifications.core.provider.SMSProvider;
import com.aarmas.notifications.model.SMSNotification;

public final class SMSChannel implements Channel<SMSNotification> {
    private final ProviderRegistry registry;
    private final ProviderSelector selector;

    public SMSChannel(ProviderRegistry registry, ProviderSelector selector) {
        this.registry = registry;
        this.selector = selector;
    }

    @Override
    public SendResult send(SMSNotification n) {
        String providerName = selector.resolveProviderName(ChannelType.SMS, n.providerHint());
        SMSProvider provider = registry.get(ChannelType.SMS, providerName, SMSProvider.class);
        return provider.send(n);
    }
}