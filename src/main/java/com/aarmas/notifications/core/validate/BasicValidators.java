package com.aarmas.notifications.core.validate;

import com.aarmas.notifications.api.ChannelType;
import com.aarmas.notifications.error.ValidationException;
import com.aarmas.notifications.model.EmailNotification;
import com.aarmas.notifications.model.PushNotification;
import com.aarmas.notifications.model.SMSNotification;

import java.util.regex.Pattern;

public final class BasicValidators implements Validators {
    private static final Pattern EMAIL = Pattern.compile("^[^@\\s]+@[^@\\s]+\\.[^@\\s]+$");
    private static final Pattern E164 = Pattern.compile("^\\+[1-9]\\d{7,14}$");

    @SuppressWarnings("unchecked")
    @Override
    public <T> NotificationValidator<T> validatorFor(ChannelType channelType, Class<T> notificationType) {
        return (NotificationValidator<T>) switch (channelType) {
            case EMAIL -> (NotificationValidator<EmailNotification>) this::validateEmail;
            case SMS -> (NotificationValidator<SMSNotification>) this::validateSMS;
            case PUSH -> (NotificationValidator<PushNotification>) this::validatePush;
        };
    }

    private void validateEmail(EmailNotification n) {
        if (n == null) throw new ValidationException("Email notification is null");
        if (n.to() == null || !EMAIL.matcher(n.to()).matches()) throw new ValidationException("Invalid email: " + n.to());
        if (n.subject() == null || n.subject().isBlank()) throw new ValidationException("Email subject is required");
        if (n.body() == null || n.body().isBlank()) throw new ValidationException("Email body is required");
    }

    private void validateSMS(SMSNotification n) {
        if (n == null) throw new ValidationException("SMS notification is null");
        if (n.phoneNumber() == null || !E164.matcher(n.phoneNumber()).matches()) throw new ValidationException("Invalid E.164 phone: " + n.phoneNumber());
        if (n.body() == null || n.body().isBlank()) throw new ValidationException("SMS body is required");
    }

    private void validatePush(PushNotification n) {
        if (n == null) throw new ValidationException("Push notification is null");
        if (n.deviceToken() == null || n.deviceToken().isBlank()) throw new ValidationException("deviceToken is required");
        if (n.title() == null || n.title().isBlank()) throw new ValidationException("Push title is required");
        if (n.body() == null || n.body().isBlank()) throw new ValidationException("Push body is required");
    }
}