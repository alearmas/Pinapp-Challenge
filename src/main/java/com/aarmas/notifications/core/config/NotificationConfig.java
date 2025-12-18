package com.aarmas.notifications.core.config;

import com.aarmas.notifications.core.provider.ProviderRegistry;
import com.aarmas.notifications.core.provider.ProviderSelector;
import com.aarmas.notifications.core.retry.NoRetryPolicy;
import com.aarmas.notifications.core.retry.RetryExecutor;
import com.aarmas.notifications.core.retry.RetryPolicy;
import com.aarmas.notifications.core.validate.BasicValidators;
import com.aarmas.notifications.core.validate.Validators;

import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.ForkJoinPool;

public final class NotificationConfig {
    public final ProviderRegistry registry;
    public final ProviderSelector selector;
    public final Validators validators;
    public final RetryExecutor retry;
    public final Executor executor;

    private NotificationConfig(ProviderRegistry registry, Validators validators, RetryPolicy retryPolicy, Executor executor) {
        this.registry = Objects.requireNonNull(registry);
        this.selector = new ProviderSelector(registry);
        this.validators = Objects.requireNonNullElseGet(validators, BasicValidators::new);
        this.retry = new RetryExecutor(Objects.requireNonNullElseGet(retryPolicy, NoRetryPolicy::new));
        this.executor = Objects.requireNonNullElse(executor, ForkJoinPool.commonPool());
    }

    public static Builder builder() { return new Builder(); }

    public static final class Builder {
        private final ProviderRegistry registry = new ProviderRegistry();
        private Validators validators;
        private RetryPolicy retryPolicy;
        private Executor executor;

        public ProviderRegistry registry() { return registry; }
        public Builder validators(Validators v) { this.validators = v; return this; }
        public Builder retryPolicy(RetryPolicy p) { this.retryPolicy = p; return this; }
        public Builder executor(Executor e) { this.executor = e; return this; }

        public NotificationConfig build() {
            return new NotificationConfig(registry, validators, retryPolicy, executor);
        }
    }
}