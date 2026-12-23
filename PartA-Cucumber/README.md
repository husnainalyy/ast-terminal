# Part A — Shopping Cart BDD (Cucumber + JUnit 5)

Behaviour-Driven Development for a `shop.Cart` shopping cart, written in Gherkin and wired to
Java with Cucumber 7, JUnit 5 and Maven.

## System under test

`src/main/java/shop/Cart.java` implements these rules:

| Area | Rule |
|------|------|
| Catalogue | Pen $2, Notebook $5, Backpack $40, Headphones $60. Max 10 of any one item. |
| Adding items | Quantity ≥ 1 (`Quantity must be at least 1`); re-adding increases quantity; over 10 is refused (`Cannot have more than 10 of any item`). |
| Discount codes | `SAVE10` = 10% off any subtotal. `SAVE20` = 20% off when subtotal ≥ $100 (else `SAVE20 requires a subtotal of at least $100`). Anything else → `Invalid code`. |
| Shipping | $5, free when the discounted subtotal is ≥ $50. |

All invalid actions throw `IllegalArgumentException` with an exact message so steps can assert on it.

## Requirements

- Java 17 or newer
- Maven 3.8+

## Setup & run

```bash
# Run the whole suite (also produces the HTML + JSON reports)
mvn clean test
```

The runner is `src/test/java/shop/RunCucumberTest.java`
(`@Suite`, `@IncludeEngines("cucumber")`, `@SelectClasspathResource("features")`).

### Run by tag (Task 2E)

```bash
mvn test -Dcucumber.filter.tags="@smoke"             # smoke scenarios only
mvn test -Dcucumber.filter.tags="@regression"        # regression scenarios
mvn test -Dcucumber.filter.tags="@negative"          # negative scenarios
mvn test -Dcucumber.filter.tags="not @negative"      # exclude the negatives
mvn test -Dcucumber.filter.tags="@smoke or @negative"
```

Defaults (glue package, report plugins) live in
`src/test/resources/junit-platform.properties`.

## Reports (Task 2F)

After `mvn test`:

- HTML → `target/cucumber-report/cucumber.html`
- JSON → `target/cucumber-report/cucumber.json`

A committed copy is kept in [`reports/cucumber.html`](reports/cucumber.html) so it survives `mvn clean`.

## How the requirements map to the code

| Requirement | Where |
|-------------|-------|
| 1A Setup / runner | `pom.xml`, `RunCucumberTest.java` |
| 1B Feature file (6+ scenarios) | `src/test/resources/features/cart.feature` |
| 1C Step definitions, Cucumber Expressions (`{int}`, `{string}`, `{money}`, `{code}`), reused steps | `src/test/java/shop/CartSteps.java` |
| 1D Implementation (logic out of steps) | `src/main/java/shop/Cart.java` |
| 1E Negative scenarios (qty 0, 11th unit, absent after removal) | `cart.feature` `@negative` |
| 2A Background + Scenario Outline (6 rows) | `cart.feature` |
| 2B Data table via `asMaps()` | `theCustomerAddsTheseItems` in `CartSteps.java` |
| 2C Custom `@ParameterType` (`{money}`, `{code}`) | `CartSteps.java` |
| 2D Hooks `@Before` / `@After` / `@AfterStep` | `CartSteps.java` |
| 2E Tags + config | `cart.feature`, `junit-platform.properties` |
| 2F HTML + JSON reporting | `junit-platform.properties`, `reports/` |
| 2G Shared `World` via picocontainer + expected errors | `World.java`, `CartSteps.java` (`capture`, `the action is refused with`) |

## Results

`Tests run: 17, Failures: 0, Errors: 0` — all scenarios pass (see `../Images/A-1` and `A-2`).
