package com.aarmas.notifications.core.retry;

import java.time.Duration;

public interface RetryPolicy {

    boolean shouldRetry(int attempt, Throwable error);
    Duration backoff(int attempt);
    int maxAttempts();

}