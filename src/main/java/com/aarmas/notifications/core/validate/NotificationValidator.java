package com.aarmas.notifications.core.validate;

public interface NotificationValidator<T> {
    void validate(T notification);
}