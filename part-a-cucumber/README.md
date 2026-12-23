# Part A — Shopping Cart BDD (Cucumber 7 + JUnit 5)

Behaviour-Driven Development of a `shop.Cart` system using **Java 17+, Maven,
Cucumber 7 and JUnit 5**. All business logic lives in `Cart.java`; the Cucumber
steps only drive it.

## System Under Test — business rules

| Area | Rule |
|------|------|
| Catalogue | Pen \$2, Notebook \$5, Backpack \$40, Headphones \$60 |
| Max quantity | At most **10** of any one item |
| Adding items | Quantity must be ≥ 1 (`Quantity must be at least 1`); adding an existing item increases its quantity; going over 10 → `Cannot have more than 10 of any item` |
| Discount codes | `SAVE10` → 10% off any subtotal · `SAVE20` → 20% off **only when subtotal ≥ \$100** · any other code → `Invalid code` |
| Shipping | \$5, but **free when the discounted subtotal ≥ \$50** |

> Design note: `SAVE20` is a *valid* code. When the subtotal is below \$100 it is
> accepted but simply applies no reduction (it is not an error). Only unknown
> codes raise `Invalid code`.

## Project layout

```
part-a-cucumber/
├── pom.xml
├── src/main/java/shop/
│   ├── Cart.java              # System Under Test (all business logic)
│   └── CartException.java     # thrown on invalid actions; message is asserted on
└── src/test/
    ├── java/shop/
    │   ├── RunCucumberTest.java         # @Suite runner (JUnit 5 platform)
    │   ├── World.java                   # shared state (cart + last error), DI-injected
    │   └── steps/
    │       ├── CartSteps.java           # step definitions
    │       ├── Hooks.java               # @Before / @After / @AfterStep
    │       └── ParameterTypes.java      # custom {money} and {code} types
    └── resources/
        ├── features/
        │   ├── cart.feature             # Task 1 scenarios + 3 negatives
        │   └── discounts.feature        # Task 2: outline, data table, errors
        └── junit-platform.properties    # glue, plugins (HTML+JSON), tag defaults
```

## Setup

Requires JDK 17+ and Maven. Check with:

```bash
java -version
mvn -version
```

## Run commands

Run the whole suite:

```bash
mvn test
```

HTML and JSON reports are written to `target/cucumber-report/` (a committed copy
lives in `reports/`).

### Run scenarios by tag (Task 2E)

```bash
mvn test -Dcucumber.filter.tags="@smoke"
mvn test -Dcucumber.filter.tags="@regression"
mvn test -Dcucumber.filter.tags="@negative"
```

Exclude a group:

```bash
mvn test -Dcucumber.filter.tags="not @negative"
```

Combine tags:

```bash
mvn test -Dcucumber.filter.tags="@smoke and not @negative"
```

Defaults (glue, report plugins, base tag filter) are in
`src/test/resources/junit-platform.properties`.

## What each task item maps to

| Lab item | Where |
|----------|-------|
| 1A Setup + runner | `pom.xml`, `RunCucumberTest.java` |
| 1B Feature file (6+ scenarios) | `cart.feature` |
| 1C Step definitions ({string}/{int}/{double}, 8+ reused) | `CartSteps.java` |
| 1D Implementation | `Cart.java` |
| 1E Negative scenarios (qty 0, 11th unit, absent after removal) | `cart.feature` `@negative` |
| 2A Background + Scenario Outline (Examples ≥ 6 rows) | `discounts.feature` |
| 2B Data Table (`asMaps()`) | `discounts.feature` + `theCustomerAddsTheseItems` |
| 2C Custom `@ParameterType` ({money}, {code}) | `ParameterTypes.java` |
| 2D Hooks (`@Before`/`@After`/`@AfterStep`) | `Hooks.java` |
| 2E Tags + config | tags in features, `junit-platform.properties` |
| 2F Reporting (HTML + JSON) | `junit-platform.properties`, `reports/` |
| 2G Shared state + expected errors (picocontainer) | `World.java`, `CartSteps` try/catch, 3 error scenarios |

## Results

`Tests run: 21, Failures: 0, Errors: 0` — see `screenshots/01-all-scenarios-passing.jpg`.
