package com.aarmas.notifications.api;

import com.aarmas.notifications.core.channel.EmailChannel;
import com.aarmas.notifications.core.channel.PushChannel;
import com.aarmas.notifications.core.channel.SMSChannel;
import com.aarmas.notifications.core.config.NotificationConfig;
import com.aarmas.notifications.core.provider.EmailProvider;
import com.aarmas.notifications.core.provider.PushProvider;
import com.aarmas.notifications.core.provider.SMSProvider;
import com.aarmas.notifications.core.retry.RetryPolicy;
import com.aarmas.notifications.core.validate.Validators;
import com.aarmas.notifications.error.ConfigurationException;
import com.aarmas.notifications.model.EmailNotification;
import com.aarmas.notifications.model.SMSNotification;
import com.aarmas.notifications.model.PushNotification;

import java.util.List;
import java.util.Objects;
import java.util.concurrent.CompletableFuture;

import static com.aarmas.notifications.api.ChannelType.*;

public final class NotificationClient {
    private final NotificationConfig cfg;
    private final EmailChannel emailChannel;
    private final SMSChannel smsChannel;
    private final PushChannel pushChannel;

    private NotificationClient(NotificationConfig cfg) {
        this.cfg = Objects.requireNonNull(cfg);
        this.emailChannel = new EmailChannel(cfg.registry, cfg.selector);
        this.smsChannel = new SMSChannel(cfg.registry, cfg.selector);
        this.pushChannel = new PushChannel(cfg.registry, cfg.selector);
    }

    public static Builder builder() { return new Builder(); }

    public SendResult send(Notification notification) {
        Objects.requireNonNull(notification, "notification");
        return switch (notification.channel()) {
            case EMAIL -> sendEmail((EmailNotification) notification);
            case SMS -> sendSMS((SMSNotification) notification);
            case PUSH -> sendPush((PushNotification) notification);
        };
    }

    public CompletableFuture<SendResult> sendAsync(Notification notification) {
        return CompletableFuture.supplyAsync(() -> send(notification), cfg.executor);
    }

    public BatchResult sendBatch(List<? extends Notification> batch) {
        var results = batch.stream().map(this::send).toList();
        return new BatchResult(results);
    }

    public CompletableFuture<BatchResult> sendBatchAsync(List<? extends Notification> batch) {
        var futures = batch.stream().map(this::sendAsync).toList();
        return CompletableFuture
                .allOf(futures.toArray(CompletableFuture[]::new))
                .thenApply(__ -> futures.stream().map(CompletableFuture::join).toList())
                .thenApply(BatchResult::new);
    }

    private SendResult sendEmail(EmailNotification n) {
        cfg.validators.validatorFor(EMAIL, EmailNotification.class).validate(n);
        ensureDefaultConfigured(EMAIL);
        return cfg.retry.execute(() -> emailChannel.send(n));
    }

    private SendResult sendSMS(SMSNotification n) {
        cfg.validators.validatorFor(SMS, SMSNotification.class).validate(n);
        ensureDefaultConfigured(SMS);
        return cfg.retry.execute(() -> smsChannel.send(n));
    }

    private SendResult sendPush(PushNotification n) {
        cfg.validators.validatorFor(PUSH, PushNotification.class).validate(n);
        ensureDefaultConfigured(PUSH);
        return cfg.retry.execute(() -> pushChannel.send(n));
    }

    private void ensureDefaultConfigured(ChannelType channel) {
        try {
            cfg.registry.defaultProviderName(channel);
        } catch (ConfigurationException e) {
            throw e;
        }
    }

    public static final class Builder {
        private final NotificationConfig.Builder cfg = NotificationConfig.builder();

        public Builder registerEmailProvider(String name, EmailProvider provider) {
            cfg.registry().register(EMAIL, name, provider);
            return this;
        }
        public Builder registerSMSProvider(String name, SMSProvider provider) {
            cfg.registry().register(SMS, name, provider);
            return this;
        }
        public Builder registerPushProvider(String name, PushProvider provider) {
            cfg.registry().register(PUSH, name, provider);
            return this;
        }

        public Builder defaultEmailProvider(String name) { cfg.registry().setDefault(EMAIL, name); return this; }
        public Builder defaultSMSProvider(String name) { cfg.registry().setDefault(SMS, name); return this; }
        public Builder defaultPushProvider(String name) { cfg.registry().setDefault(PUSH, name); return this; }

        public Builder validators(Validators validators) { cfg.validators(validators); return this; }
        public Builder retryPolicy(RetryPolicy retryPolicy) { cfg.retryPolicy(retryPolicy); return this; }
        public Builder executor(java.util.concurrent.Executor executor) { cfg.executor(executor); return this; }

        public NotificationClient build() { return new NotificationClient(cfg.build()); }
    }
}