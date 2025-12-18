package com.aarmas.notifications.core.provider;

import com.aarmas.notifications.api.SendResult;
import com.aarmas.notifications.model.EmailNotification;

public interface EmailProvider {

    String name();
    SendResult send(EmailNotification notification);

}
