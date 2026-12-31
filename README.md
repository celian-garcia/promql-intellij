# PromQL for IntelliJ

An experimental IntelliJ Platform plugin that adds syntax highlighting for
`.promql` files and injects PromQL into `expr` fields under Prometheus
`groups[].rules[]` YAML rules.

The initial version focuses on syntax highlighting and injection. It does not
yet parse PromQL, validate expressions, or provide metric-aware completion.

## Build

Requires JDK 25 or newer and Gradle 9.9.4 (the wrapper is provided).

```sh
./gradlew test
./gradlew buildPlugin
```

The plugin ZIP is written to `build/distributions/`.
To use an installed IntelliJ IDEA instead of downloading the platform, pass
`-PlocalIdeaPath="/path/to/IntelliJ IDEA.app"`.

## Try it in IntelliJ IDEA

Run `./gradlew runIde`, open a Prometheus rules YAML file, and check an `expr`
value under `groups[].rules[]`. Standalone `.promql` files use the same
highlighter.

Example:

```yaml
groups:
  - name: example
    rules:
      - alert: HighErrorRate
        expr: rate(http_requests_total{status="500"}[5m]) > 0
```

## Known limitations

- The lexer is a lightweight highlighter, not a PromQL parser.
- YAML injection intentionally targets `expr` values under a `groups`/`rules`
  hierarchy; it does not yet validate the complete Prometheus rule schema.
- Metric names and labels are highlighted as identifiers; completion and
  diagnostics require datasource or language-server integration.
