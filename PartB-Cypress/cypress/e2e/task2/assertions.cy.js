/// <reference types="cypress" />

// Task 2 — Assertion practice + a negative assertion.
describe("Task 2 - Assertions", () => {
  beforeEach(() => {
    cy.visit("/");
  });

  // Assertion 1 — be.visible
  it("asserts the login logo is visible", () => {
    cy.get(".login_logo").should("be.visible");
  });

  // Assertion 2 — have.text
  it("asserts the login logo text", () => {
    cy.get(".login_logo").should("have.text", "Swag Labs");
  });

  // Assertion 3 — have.attr
  it("asserts the login button has a submit type", () => {
    cy.get("#login-button").should("have.attr", "type", "submit");
  });

  // Negative assertion — the element does NOT exist before logging in.
  it("asserts the inventory list does not exist on the login page", () => {
    cy.get(".inventory_list").should("not.exist");
  });
});
