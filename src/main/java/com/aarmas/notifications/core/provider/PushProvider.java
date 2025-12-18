package com.aarmas.notifications.core.provider;

import com.aarmas.notifications.api.SendResult;
import com.aarmas.notifications.model.PushNotification;

public interface PushProvider {

    String name();
    SendResult send(PushNotification notification);

}
