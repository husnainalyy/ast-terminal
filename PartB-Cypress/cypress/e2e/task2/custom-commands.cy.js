/// <reference types="cypress" />

// Task 2 — Custom command + beforeEach hook.
describe("Task 2 - Custom Command", () => {
  // beforeEach hook: visit once instead of repeating it in every test.
  beforeEach(() => {
    cy.visit("/");
  });

  it("logs in using the custom cy.login() command", () => {
    cy.login("standard_user", "secret_sauce");

    cy.url().should("include", "/inventory.html");
    cy.get(".inventory_list").should("be.visible");
  });

  it("reuses cy.login() with invalid credentials and asserts the error", () => {
    cy.login("standard_user", "wrong_password");

    cy.get('[data-test="error"]')
      .should("be.visible")
      .and("contain.text", "do not match");
  });
});
