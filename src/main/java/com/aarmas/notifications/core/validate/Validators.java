package com.aarmas.notifications.core.validate;

import com.aarmas.notifications.api.ChannelType;

public interface Validators {
    <T> NotificationValidator<T> validatorFor(ChannelType channelType, Class<T> notificationType);
}