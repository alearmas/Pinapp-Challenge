package com.aarmas.notifications.core.provider;

import com.aarmas.notifications.api.ChannelType;

public final class ProviderSelector {
    private final ProviderRegistry registry;

    public ProviderSelector(ProviderRegistry registry) {
        this.registry = registry;
    }

    public String resolveProviderName(ChannelType channelType, String providerHint) {
        if (providerHint != null && !providerHint.isBlank()) return providerHint;
        return registry.defaultProviderName(channelType);
    }
}