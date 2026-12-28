# Different cases of Aspects usage

![Maven Build](https://github.com/andrei-punko/aspectj-sandbox/workflows/Java%20CI%20with%20Maven/badge.svg)
[![Coverage](.github/badges/jacoco.svg)](https://github.com/andrei-punko/aspectj-sandbox/actions/workflows/test-coverage.yml)

Based on [this article](https://www.baeldung.com/aspectj)

## Prerequisites

- JDK 21
- Maven 3

## Weaving types covered

- [Compile-time weaving](compile-time-weaving)
- [Post-compile-time weaving](post-compile-time-weaving)
  with [sources](stub-sources-for-post-compile-weaving) for it
- [Load-time weaving](load-time-weaving)

## How to build

```shell
./mvnw clean verify
```

On Windows use `mvnw.cmd`.

Each weaving module (`compile-time-weaving`,
`post-compile-time-weaving`, `load-time-weaving`) contains a test that
runs the same `User` scenario and checks the log collected by
`LogsCollector`, so the test proves that weaving actually happened for
the chosen weaving type.

- `compile-time-weaving` — the aspect is woven by `aspectj-maven-plugin`
  while compiling the module itself.
- `stub-sources-for-post-compile-weaving` — pre-compiled classes used as
  a weaving target by `post-compile-time-weaving`.
- `post-compile-time-weaving` — the aspect is woven into the classes from
  `stub-sources-for-post-compile-weaving` at build time.
- `load-time-weaving` — weaving is performed by `aspectjweaver` at class
  load time, configured in `META-INF/aop.xml`.
- `coverage-report` — aggregates JaCoCo coverage across the weaving modules.

Shared sources (`User`, `LogsCollector`, `CustomUserAspect`, and the
scenario test) live in `shared/` and are added to the relevant modules via
`build-helper-maven-plugin`, so each weaving type compiles and weaves them
in its own way.

## Test coverage

The `Test coverage` GitHub Actions workflow is triggered manually
(`workflow_dispatch`). It builds the project, regenerates
`.github/badges/jacoco.svg` from the aggregate JaCoCo report and uploads
the report as an artifact.
