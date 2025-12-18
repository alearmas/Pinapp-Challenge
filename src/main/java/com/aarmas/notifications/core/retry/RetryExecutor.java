package com.aarmas.notifications.core.retry;

import com.aarmas.notifications.error.DeliveryException;

import java.util.concurrent.Callable;

public final class RetryExecutor {
    private final RetryPolicy policy;

    public RetryExecutor(RetryPolicy policy) {
        this.policy = policy;
    }

    public <T> T execute(Callable<T> action) {
        int attempt = 1;
        while (true) {
            try {
                return action.call();
            } catch (Exception e) {
                if (attempt >= policy.maxAttempts() || !policy.shouldRetry(attempt, e)) {
                    throw (e instanceof DeliveryException) ? (DeliveryException) e : new DeliveryException("Delivery failed", e);
                }
                try {
                    Thread.sleep(policy.backoff(attempt).toMillis());
                } catch (InterruptedException ie) {
                    Thread.currentThread().interrupt();
                    throw new DeliveryException("Retry interrupted", ie);
                }
                attempt++;
            }
        }
    }
}
