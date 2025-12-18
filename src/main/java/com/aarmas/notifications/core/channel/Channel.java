package com.aarmas.notifications.core.channel;

import com.aarmas.notifications.api.SendResult;

public interface Channel<T> {
    SendResult send(T notification);
}
