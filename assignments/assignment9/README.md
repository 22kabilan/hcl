# Assignment 9: Logging and Monitoring

## What is here
| Item | Location |
|---|---|
| Spring Boot application with SLF4J | `src/main/java`, `pom.xml` |
| Sanitized log extract (submission) | `output/sample-log.txt` |
| Test output | `output/test-output.txt` |
| Monitoring checklist (submission) | `MONITORING_CHECKLIST.md` |

## Important: how the output was produced
The log and test output come from real runs of `LoggingDemo` and `LoggingTests` with SLF4J 1.7 and Logback 1.2.
These use the same `OrderProcessor` and `logback.xml` as the web application.
**The Spring Boot layer (application class, controller, filter, pom.xml) was not compiled or run**, because
Spring dependencies could not be downloaded where this was prepared. Run it once before submitting.

## Run
Spring Boot app (JDK 21, Maven, internet access):

    mvn spring-boot:run

    curl -i -X POST localhost:8080/orders -H "Content-Type: application/json" \
         -H "X-Correlation-ID: req-success-001" \
         -d '{"customerEmail":"asha@example.com","quantity":2,"paymentToken":"tok_FAKE123"}'

Use `"quantity":0` for a validation failure (400) and `"quantity":99` for a service failure (503).
These commands use macOS/Linux shell syntax.

Demo and tests without Spring (Linux): `./run-local.sh`

## Log levels
| Event | Level | Reason |
|---|---|---|
| Application startup | INFO | Normal, useful lifecycle event |
| Validation failure | WARN | Bad client input; the service is healthy. Very busy APIs may use INFO |
| Service failure | ERROR | A valid request could not be served; includes the stack trace |
| Internal detail | DEBUG | Off by default |

## Correlation ID
`CorrelationIdFilter` accepts a safe `X-Correlation-ID` header or generates a UUID, stores it in SLF4J's MDC,
returns it in the response and clears it afterwards. Every request log line shows it as `cid=`.
Startup lines show `cid=none` because no request exists yet.

## Log review: what was removed
| Risk | Unsafe practice | Fix |
|---|---|---|
| Payment token | Logging the whole request object | `OrderRequest.toString()` shows only quantity |
| Personal data | Logging the customer's email | Business log lines use `orderId` instead |
| Password or token logged by mistake | `log.warn("password={}", p)` | Logback pattern masks it |
| Forged log lines | Logging any header value | Correlation ID is checked against an allow-list |

The `req-masking-004` line is a deliberate test of the masking, using fake values.
Pattern masking is only a backup: it covers the message text in `key=value` or `key: value` form,
not every format (such as JSON) and not exception messages in stack traces.
