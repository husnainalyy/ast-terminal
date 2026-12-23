# Automated Software Testing — Lab Project (CSE482)

Course: Automated Software Testing (BSE, Semester 8) · COMSATS University Islamabad, Lahore Campus

This repository contains all three parts of the final lab project, each in its own folder.

| Part | Topic | Folder | Status |
|------|-------|--------|--------|
| A | BDD with Cucumber (Shopping Cart) | [`PartA-Cucumber/`](PartA-Cucumber/) | ✅ 17/17 scenarios pass |
| B | E2E testing with Cypress (SauceDemo) | [`PartB-Cypress/`](PartB-Cypress/) | ✅ Task-1 + Task-2 specs pass |
| C | Penetration testing — DVWA SQL Injection (High) | [`PartC-DVWA-SQLi/`](PartC-DVWA-SQLi/) | ✅ Full writeup + answers |

## Quick start

```bash
# Part A — Cucumber (Java 17+, Maven)
cd PartA-Cucumber && mvn clean test

# Part B — Cypress (Node 18+)
cd PartB-Cypress && npm install && npm test
```

Each part has its own README with full setup, run commands and how every lab requirement maps to
the code.

- **Part A** — `shop.Cart` under test, a Gherkin feature file, step definitions, hooks, a data
  table, a scenario outline, custom parameter types, tags, HTML/JSON reports, and a shared `World`
  via picocontainer.
- **Part B** — login / navigation / form tests, assertion types, a negative assertion, an alias,
  a custom `cy.login()` command, and `beforeEach` hooks, organised under `cypress/e2e/task1` and
  `cypress/e2e/task2`.
- **Part C** — DVWA SQL Injection (High) walkthrough: Stages 1–8, every query with an explanation,
  the full hash dump, cracked plaintexts, and answers to all six questions. **Local DVWA lab only.**

## Screenshots

All run and attack screenshots are in [`Images/`](Images) and are also embedded in
`Lab-Project-Submission.docx`.
