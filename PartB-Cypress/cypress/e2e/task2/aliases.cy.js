/// <reference types="cypress" />

// Task 2 — Alias practice.
describe("Task 2 - Aliases", () => {
  beforeEach(() => {
    cy.visit("/");
  });

  it("saves the username field as an alias and reuses it", () => {
    // Save the element as an alias...
    cy.get("#user-name").as("usernameField");

    // ...then interact with it later via the alias.
    cy.get("@usernameField").type("standard_user");
    cy.get("@usernameField").should("have.value", "standard_user");

    cy.get("#password").type("secret_sauce");
    cy.get("#login-button").click();
    cy.url().should("include", "/inventory.html");
  });
});
