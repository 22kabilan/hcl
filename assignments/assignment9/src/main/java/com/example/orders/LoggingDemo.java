package com.example.orders;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.slf4j.MDC;

/** Runs the logging scenarios without a web server. All data is fake. */
public class LoggingDemo {
    private static final Logger log = LoggerFactory.getLogger(LoggingDemo.class);

    public static void main(String[] args) {
        log.info("Logging demo started");
        OrderProcessor processor = new OrderProcessor(new SimulatedPaymentGateway());

        run("req-success-001", () -> processor.process(new OrderRequest("asha@example.com", 2, "tok_FAKE123")));
        run("req-invalid-002", () -> processor.process(new OrderRequest("asha@example.com", 0, "tok_FAKE123")));
        run("req-outage-003", () -> processor.process(new OrderRequest("asha@example.com", 99, "tok_FAKE123")));
        // Deliberately careless line, to prove the masking safety net works.
        run("req-masking-004", () -> log.warn("Masking check email={} password={} token={} Authorization: Bearer {}",
                "asha@example.com", "FakePass!1", "tok_FAKE123", "abc.def.ghi"));
    }

    private static void run(String id, Runnable action) {
        MDC.put(CorrelationId.MDC_KEY, CorrelationId.resolve(id));
        try {
            action.run();
        } finally {
            MDC.remove(CorrelationId.MDC_KEY);
        }
    }
}
