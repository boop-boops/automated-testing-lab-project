# Part A: Cucumber BDD (Shopping Cart)

Behaviour driven tests for a small shopping cart class (`shop.Cart`) using Java, Maven, Cucumber 7 and JUnit 5.

Versions I used: Java 21 (any Java 17 or newer works), Maven 3.9.16, Cucumber 7.34.9, JUnit 5.14.5.

## Setup

1. Install a JDK (17 or newer) and Maven. Check them with `java -version` and `mvn -v`.
2. Open a terminal in the `part-a-cucumber` folder.
3. Run `mvn test`. The first run downloads the dependencies.

## Project structure

| Path | What it is |
|---|---|
| `pom.xml` | Maven project with cucumber-java, cucumber-junit-platform-engine, cucumber-picocontainer, junit-platform-suite and junit-jupiter |
| `src/main/java/shop/Cart.java` | The shopping cart (system under test) |
| `src/test/resources/features/cart.feature` | Feature file with all the scenarios |
| `src/test/java/shop/RunCucumberTest.java` | Runner with `@Suite`, `@IncludeEngines("cucumber")` and `@SelectClasspathResource("features")` |
| `src/test/java/shop/steps/CartSteps.java` | Step definitions |
| `src/test/java/shop/steps/World.java` | Shared state (cart and caught exception), injected with picocontainer |
| `src/test/java/shop/steps/Hooks.java` | `@Before`, `@After` and `@AfterStep` hooks |
| `src/test/java/shop/steps/ParameterTypes.java` | Custom `{money}` parameter type for amounts like `$12.50` |
| `src/test/resources/junit-platform.properties` | Default settings (glue, plugins for the reports) |
| `reports/` | HTML and JSON report from the last full run |
| `screenshots/` | Screenshots of the runs |

## Run commands

Run all scenarios:

```
mvn test
```

Run one group of tags:

```
mvn test -Dcucumber.filter.tags="@smoke"
mvn test -Dcucumber.filter.tags="@regression"
mvn test -Dcucumber.filter.tags="@negative"
```

Run everything except one group:

```
mvn test -Dcucumber.filter.tags="not @negative"
```

| Tag | Scenarios |
|---|---|
| `@smoke` | 3 (add one item, add the same item twice, empty cart) |
| `@regression` | 10 (remove, mixed items, shipping, and the 6 rows of the discount outline) |
| `@negative` | 4 (quantity 0, eleventh unit, removed item, invalid code) |

The scenarios that are not selected show as skipped in the Maven summary.

## Reports

`junit-platform.properties` sets `cucumber.plugin` to make an HTML report and a JSON report:

- `reports/cucumber-report.html`
- `reports/cucumber-report.json`

They are made again on every run.

## Screenshots

1. `1-undefined-step-snippets.png`: first `mvn test` before writing the steps, with the snippets Cucumber printed
2. `2-all-scenarios-passing.png`: all 17 scenarios passing
3. `3-tag-run-smoke.png`: tag run with `@smoke`
4. `4-html-report.png`: the HTML report (17 of 17 passed)
