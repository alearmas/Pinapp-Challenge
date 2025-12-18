package com.aarmas.notifications.core.provider;

import com.aarmas.notifications.api.SendResult;
import com.aarmas.notifications.model.SMSNotification;

public interface SMSProvider {

    String name();
    SendResult send(SMSNotification notification);

}
