# Part A: Cucumber BDD (Shopping Cart)

Cucumber tests for a small shopping cart class (`shop.Cart`) using Java, Maven, Cucumber 7 and JUnit 5.

Versions used: Java 21, Maven 3.9.16, Cucumber 7.34.9, JUnit 5.14.5. Any Java 17 or newer should work.

## Setup

1. Install a JDK (17 or newer) and Maven. Check with `java -version` and `mvn -v`.
2. Open a terminal in the `part-a-cucumber` folder.
3. Run `mvn test`. The first run downloads the dependencies.

## Run commands

Run all scenarios:

```
mvn test
```

Run by tag:

```
mvn test -Dcucumber.filter.tags="@smoke"
mvn test -Dcucumber.filter.tags="@regression"
mvn test -Dcucumber.filter.tags="@negative"
```

Run everything except the negative tests:

```
mvn test -Dcucumber.filter.tags="not @negative"
```

Scenarios that are not selected show as skipped in the Maven summary.

## Reports

`cucumber.plugin` in `junit-platform.properties` makes an HTML and a JSON report on every run:

- reports/cucumber-report.html
- reports/cucumber-report.json

## Screenshots

1. 1-undefined-step-snippets.png: first run before writing the steps, with the snippets Cucumber printed
2. 2-all-scenarios-passing.png: all 17 scenarios passing
3. 3-tag-run-smoke.png: tag run with @smoke
4. 4-html-report.png: the HTML report
