/// <reference types="cypress" />

// Task 1 — Login tests against SauceDemo (https://www.saucedemo.com)
describe("Task 1 - Login", () => {
  beforeEach(() => {
    cy.visit("/");
  });

  // Login Test 1: valid credentials land on the inventory (home) page.
  it("logs in with valid credentials and reaches the inventory page", () => {
    cy.get("#user-name").type("standard_user");
    cy.get("#password").type("secret_sauce");
    cy.get("#login-button").click();

    cy.url().should("include", "/inventory.html");
    cy.get(".inventory_list").should("be.visible");
    cy.get(".title").should("have.text", "Products");
  });

  // Login Test 2: an incorrect password shows an error message.
  it("shows an error when the password is incorrect", () => {
    cy.get("#user-name").type("standard_user");
    cy.get("#password").type("wrong_password");
    cy.get("#login-button").click();

    cy.get('[data-test="error"]')
      .should("be.visible")
      .and("contain.text", "Username and password do not match");
    cy.url().should("not.include", "/inventory.html");
  });

  // Login Test 3: empty fields produce a validation message.
  it("shows a validation message when both fields are empty", () => {
    cy.get("#login-button").click();

    cy.get('[data-test="error"]')
      .should("be.visible")
      .and("contain.text", "Username is required");
  });
});
