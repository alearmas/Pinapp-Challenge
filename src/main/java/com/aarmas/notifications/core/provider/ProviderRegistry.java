package com.aarmas.notifications.core.provider;

import com.aarmas.notifications.api.ChannelType;
import com.aarmas.notifications.error.ConfigurationException;

import java.util.HashMap;
import java.util.Map;

public final class ProviderRegistry {
    private final Map<ChannelType, Map<String, Object>> providersByChannel = new HashMap<>();
    private final Map<ChannelType, String> defaultProviderByChannel = new HashMap<>();

    public <T> void register(ChannelType channelType, String name, T provider) {
        providersByChannel.computeIfAbsent(channelType, __ -> new HashMap<>()).put(name, provider);
    }

    public void setDefault(ChannelType channelType, String providerName) {
        defaultProviderByChannel.put(channelType, providerName);
    }

    public String defaultProviderName(ChannelType channelType) {
        var p = defaultProviderByChannel.get(channelType);
        if (p == null || p.isBlank()) throw new ConfigurationException("No default provider configured for channel: " + channelType);
        return p;
    }

    @SuppressWarnings("unchecked")
    public <T> T get(ChannelType channelType, String name, Class<T> type) {
        var byName = providersByChannel.get(channelType);
        if (byName == null || !byName.containsKey(name)) {
            throw new ConfigurationException("Provider not found for channel=" + channelType + ", name=" + name);
        }
        var p = byName.get(name);
        if (!type.isInstance(p)) {
            throw new ConfigurationException("Provider type mismatch for channel=" + channelType + ", name=" + name);
        }
        return (T) p;
    }
}