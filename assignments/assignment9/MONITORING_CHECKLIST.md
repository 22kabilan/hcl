# Production Monitoring Checklist: Order Service

Thresholds are starting suggestions. Tune them against real traffic and agreed service targets.

## Availability
- [ ] External check of `/actuator/health/readiness` every 1 minute. Alert after 3 consecutive failures.
- [ ] Liveness probe on `/actuator/health/liveness` restarts a hung instance.
- [ ] Target: 99.9% successful requests per month.
- [ ] Alert if the instance count drops below the expected number.

## Latency (`http.server.requests`)
- [ ] Track p95 and p99 per endpoint.
- [ ] Warn if p95 > 500 ms for 5 minutes; page if p99 > 2 s for 5 minutes.
- [ ] Track payment provider call time and timeouts separately.

## Errors
- [ ] Alert if 5xx responses exceed 1% of requests for 5 minutes.
- [ ] Alert on a sharp rise in ERROR log lines, especially "payment service unavailable".
- [ ] Watch for spikes in 400s / "validation failed" (broken client or abuse). Do not page on single WARNs.

## Resource use
- [ ] CPU (`process.cpu.usage`): warn above 80% for 10 minutes.
- [ ] Heap (`jvm.memory.used`): warn above 85% of maximum after garbage collection.
- [ ] GC pauses (`jvm.gc.pause`): investigate long or frequent pauses.
- [ ] Threads (`jvm.threads.live`) and Tomcat busy threads: watch for steady growth or saturation.
- [ ] Disk: warn above 80% full. Set log rotation and retention.
- [ ] Database connection pool (`hikaricp.connections.pending`), once a database is added.

## Operations and security
- [ ] Logs are centralised and searchable by correlation ID.
- [ ] Every alert has an owner, a notification channel and a short runbook.
- [ ] Actuator endpoints are reachable only from the internal network or are authenticated.
- [ ] Periodically search logs for passwords, tokens and full email addresses.
