# PromQL for IntelliJ

An experimental IntelliJ Platform plugin that adds syntax highlighting for
`.promql` files and injects PromQL into `expr` fields under Prometheus
`groups[].rules[]` YAML rules.

The initial version focuses on syntax highlighting and injection. It does not
yet parse PromQL, validate expressions, or provide metric-aware completion.

## Build

Requires JDK 25 or newer and Gradle 9.9.4 (the wrapper is provided).
Initialize the shared grammar submodule after cloning:

```sh
git submodule update --init --recursive
./gradlew test
./gradlew buildPlugin
```

The plugin ZIP is written to `build/distributions/`.
To use an installed IntelliJ IDEA instead of downloading the platform, pass
`-PlocalIdeaPath="/path/to/IntelliJ IDEA.app"`.

## Install

The plugin targets IntelliJ IDEA 2026.3 (build 263) and requires the bundled
YAML, TextMate Bundles and IntelliLang plugins. Download the `promql-intellij` artifact from a
successful [CI run](https://github.com/celian-garcia/promql-intellij/actions/workflows/ci.yml)
and extract its outer archive, or build the plugin locally as described above.
In IntelliJ, open **Settings | Plugins**, select the gear icon, choose
**Install Plugin from Disk**, and select the plugin ZIP. Restart the IDE if
prompted.

CI artifacts expire and are intended for testing; this experimental plugin is
not yet published on JetBrains Marketplace.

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

- Highlighting uses the pinned [promql-textmate](https://github.com/celian-garcia/promql-textmate)
  grammar; it is not a PromQL parser. Dependabot proposes submodule updates.
- YAML injection intentionally targets `expr` values under a `groups`/`rules`
  hierarchy; it does not yet validate the complete Prometheus rule schema.
- Metric names and labels are highlighted as identifiers; completion and
  diagnostics require datasource or language-server integration.
