package com.aarmas.notifications.core.channel;

import com.aarmas.notifications.api.ChannelType;
import com.aarmas.notifications.api.SendResult;
import com.aarmas.notifications.core.provider.ProviderRegistry;
import com.aarmas.notifications.core.provider.ProviderSelector;
import com.aarmas.notifications.core.provider.PushProvider;
import com.aarmas.notifications.model.PushNotification;

public final class PushChannel implements Channel<PushNotification> {
    private final ProviderRegistry registry;
    private final ProviderSelector selector;

    public PushChannel(ProviderRegistry registry, ProviderSelector selector) {
        this.registry = registry;
        this.selector = selector;
    }

    @Override
    public SendResult send(PushNotification n) {
        String providerName = selector.resolveProviderName(ChannelType.PUSH, n.providerHint());
        PushProvider provider = registry.get(ChannelType.PUSH, providerName, PushProvider.class);
        return provider.send(n);
    }
}
