# Vendored jar fixture

A Gradle `flatDir` build whose dependencies are jars checked into `lib/`.

- `lib/internal-audit-1.0.0.jar` holds compiled classes only. No registry
  publishes it and it ships no sources. Its embedded POM declares `log4j-core`.
- `lib/log4j-core-2.14.1.jar` and `lib/log4j-api-2.14.1.jar` are the public
  artifacts from Maven Central, at a version with public CVEs.
- `app` calls `AuditTrail.record` with a request header, and `AuditTrail`
  logs it through Log4j.

So the only code path from the request to Log4j runs through the compiled
jar. A scan of this build must read that jar to follow it.
