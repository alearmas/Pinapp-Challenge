package com.aarmas.notifications.api;

public interface Notification {

    ChannelType channel();
    default String providerHint() { return ""; }

}