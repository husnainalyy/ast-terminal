# Part B — End-to-End Testing with Cypress

Cypress test suite against **SauceDemo** (https://www.saucedemo.com). Task 1 covers login,
navigation and form tests; Task 2 covers assertion types, a negative assertion, an alias, a
custom `cy.login()` command and a `beforeEach` hook.

## Requirements

- Node.js 18+ and npm

## Setup & run

```bash
npm install          # installs Cypress
npm test             # runs every spec headless (cypress run)
npm run test:task1   # Task 1 specs only
npm run test:task2   # Task 2 specs only
npm run cypress:open # interactive runner
```

## Folder structure

```
cypress/
├── e2e/
│   ├── task1/
│   │   ├── login.cy.js        # 3 login tests
│   │   ├── navigation.cy.js   # 2 navigation tests
│   │   └── form.cy.js         # 1 checkout-form test
│   └── task2/
│       ├── assertions.cy.js      # 3 assertion types + negative assertion
│       ├── aliases.cy.js         # alias practice
│       └── custom-commands.cy.js # custom cy.login() + beforeEach
├── fixtures/users.json        # test credentials
└── support/
    ├── commands.js            # cy.login() custom command
    └── e2e.js
```

## Test cases

**Task 1**
- Login: valid login → inventory page; wrong password → error; empty fields → validation message.
- Navigation: cart link opens the cart page; two pages in sequence (inventory → cart → back).
- Form: fill the checkout information form and reach the overview page.

**Task 2**
- Assertions: `be.visible`, `have.text`, `have.attr` (each on a different element).
- Negative assertion: the inventory list does `not.exist` on the login page.
- Alias: save the username field with `.as()` and reuse it via `@alias`.
- Custom command: `cy.login()` in `cypress/support/commands.js`, used in place of repeated steps.
- `beforeEach` hook: visits the site before each test.

## One thing I found difficult (required paragraph)

The hardest part was writing assertions that did not flake. My first login test clicked the
button and immediately checked the URL, which sometimes ran ahead of the page transition. I
learned that Cypress retries its commands automatically, so instead of adding `cy.wait()` I
asserted on a stable element that only appears after the action completes — the URL including
`/inventory.html` and the product list being visible. Pulling the repeated login into a custom
`cy.login()` command also kept each spec short and readable, and using SauceDemo's stable
selectors made the suite far more reliable.

## Results

`All specs passed! 12 tests, 12 passing` across the 5 spec files (see `../Images/B-1`).
