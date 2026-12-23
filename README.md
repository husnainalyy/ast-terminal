# Automated Software Testing — Final Lab (CSE482)

COMSATS University Islamabad, Lahore Campus — BSE Semester 8.
Three self-contained parts, each in its own folder.

| Part | Topic | Folder | How to run |
|------|-------|--------|------------|
| **A** | BDD with **Cucumber 7 + JUnit 5** (Shopping Cart) | [`part-a-cucumber/`](part-a-cucumber/) | `cd part-a-cucumber && mvn test` |
| **B** | E2E with **Cypress** (saucedemo.com) | [`part-b-cypress/`](part-b-cypress/) | `cd part-b-cypress && npm install && npx cypress run` |
| **C** | **DVWA SQL Injection** (High) write-up | [`part-c-dvwa/`](part-c-dvwa/) | Read [`WALKTHROUGH.md`](part-c-dvwa/WALKTHROUGH.md); run in local DVWA |

## Results at a glance

- **Part A:** `Tests run: 21, Failures: 0, Errors: 0` — HTML + JSON reports in `part-a-cucumber/reports/`.
- **Part B:** `All specs passed! 12 tests, 12 passing` across 5 spec files.
- **Part C:** full 8-stage SQLi walkthrough, hash dump, cracked passwords, and all 6 questions answered.

## Requirements

- Part A: JDK 17+ and Maven
- Part B: Node.js 18+ and npm
- Part C: a **local** DVWA instance (XAMPP/Docker) — lab use only

Each folder has its own README with full details.
