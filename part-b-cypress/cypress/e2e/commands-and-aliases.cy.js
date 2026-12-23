/// <reference types="cypress" />

// Task 2 - Custom command, aliases and the beforeEach hook.

describe("SauceDemo - Custom command and aliases", () => {
  // beforeEach hook: open the login page before every test in this file,
  // so individual tests do not repeat cy.visit().
  beforeEach(() => {
    cy.visit("/");
  });

  it("uses the custom cy.login() command instead of repeating steps", () => {
    cy.login("standard_user", "secret_sauce");
    cy.url().should("include", "/inventory.html");
    cy.get(".title").should("have.text", "Products");
  });

  it("uses an alias to re-use an element later in the same test", () => {
    // Save the username field as an alias...
    cy.get('[data-test="username"]').as("userField");

    // ...then use the alias again to interact with it.
    cy.get("@userField").type("standard_user");
    cy.get("@userField").should("have.value", "standard_user");

    cy.get('[data-test="password"]').type("secret_sauce");
    cy.get('[data-test="login-button"]').click();

    cy.url().should("include", "/inventory.html");
  });
});
