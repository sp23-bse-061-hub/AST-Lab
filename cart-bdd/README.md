# Cart BDD — Part A (Task 1 + Task 2)

Automated testing of a Shopping Cart using **Cucumber 7**, **JUnit 5** and **Maven** (Java 17+).
Behaviour Driven Development: behaviour is described in Gherkin, then connected to Java code.
Task 1 and Task 2 are in the same project (18 scenarios run together).

## What is inside

| File | Task | Purpose |
| --- | --- | --- |
| `pom.xml` | 1A | Maven setup: Java 17, Cucumber 7, JUnit 5, picocontainer |
| `src/test/java/shop/RunCucumberTest.java` | 1A | Runner (`@Suite`, `@IncludeEngines`, `@SelectClasspathResource`) |
| `src/test/resources/features/cart.feature` | 1B, 1E | 6 positive + 3 negative scenarios |
| `src/test/java/shop/CartSteps.java` | 1C | Step definitions (Cucumber Expressions, reused steps) |
| `src/main/java/shop/Cart.java` | 1D | Cart business logic (prices, max 10, discounts, shipping) |

## Requirements

- Java JDK 17 or newer (`java -version`)
- Maven (`mvn -version`) — or just use IntelliJ's bundled Maven

## How to open

Unzip, then in IntelliJ: **File -> Open** and select the `cart-bdd` folder.
When prompted, click **Load/Trust Maven project** so dependencies download.

## How to run

```
mvn test
```

All 18 scenarios should pass (9 from Task 1 + 9 from Task 2).

## Task 2 files and what they cover

| File | Task | Purpose |
| --- | --- | --- |
| `features/cart_advanced.feature` | 2A, 2B, 2E, 2G | Background, Scenario Outline, DataTable, tags, error scenarios |
| `World.java` | 2G | Shared state (cart + caught exception) injected by picocontainer |
| `Hooks.java` | 2D | `@Before`, `@After`, `@AfterStep` |
| `ParameterTypes.java` | 2C | Custom `{money}` parameter type (e.g. `$12.50`) |
| `CartAdvancedSteps.java` | 2B, 2C, 2G | DataTable step, money steps, apply-code step |
| `junit-platform.properties` | 2E, 2F | Default tags + HTML/JSON reports |

## Running by tag (2E)

```
mvn test                                        # everything
mvn test -Dcucumber.filter.tags="@smoke"        # only @smoke
mvn test -Dcucumber.filter.tags="@regression"   # only @regression
mvn test -Dcucumber.filter.tags="@negative"     # only @negative
mvn test -Dcucumber.filter.tags="not @negative" # exclude @negative
```

## Reports (2F)

After `mvn test`, open `target/cucumber-report.html` in a browser. A JSON report
is also written to `target/cucumber-report.json`. To include the HTML in your
repo, copy it into a `reports/` folder and commit it.

## Catalogue and rules

- Prices: Pen $2, Notebook $5, Backpack $40, Headphones $60; max 10 of any one item.
- Discounts: SAVE10 = 10% off; SAVE20 = 20% off when subtotal >= $100; anything else is "Invalid code".
- Shipping: $5, free when the discounted subtotal is $50 or more.

## Screenshots to capture for submission

1. The **undefined-step snippets** — delete/rename `CartSteps.java`, run `mvn test`, screenshot the snippet output, then restore the file. (Required by Task 1C.)
2. **All scenarios passing** — run `mvn test` and screenshot the green result.
