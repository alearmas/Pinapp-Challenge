package com.aarmas.notifications.core.retry;

import java.time.Duration;

public final class NoRetryPolicy implements RetryPolicy {

    @Override public boolean shouldRetry(int attempt, Throwable error) { return false; }
    @Override public Duration backoff(int attempt) { return Duration.ZERO; }
    @Override public int maxAttempts() { return 1; }

}