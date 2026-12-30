package com.example.orders;

import java.util.UUID;
import java.util.regex.Pattern;

public final class CorrelationId {
    public static final String MDC_KEY = "correlationId";
    private static final Pattern SAFE = Pattern.compile("[A-Za-z0-9-]{8,64}");

    private CorrelationId() { }

    /** Reuses the caller's ID only if it is safe to log (prevents log injection). */
    public static String resolve(String incoming) {
        if (incoming != null && SAFE.matcher(incoming).matches()) {
            return incoming;
        }
        return UUID.randomUUID().toString();
    }
}
