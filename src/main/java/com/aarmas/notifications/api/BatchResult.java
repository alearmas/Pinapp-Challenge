package com.aarmas.notifications.api;

import java.util.List;

public record BatchResult(List<SendResult> results) {
    public long sentCount() {
        return results.stream()
                .filter(r -> r.status().name().equals("SENT")).count();
    }
}
