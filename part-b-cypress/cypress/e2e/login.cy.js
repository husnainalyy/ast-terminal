/// <reference types="cypress" />

// Task 1 - Login tests (3 cases) against https://www.saucedemo.com
// Each test uses cy.visit(), cy.get() and cy.should().

describe("SauceDemo - Login", () => {
  beforeEach(() => {
    cy.visit("/");
  });

  it("Login Test 1: valid credentials land on the inventory page", () => {
    cy.get('[data-test="username"]').type("standard_user");
    cy.get('[data-test="password"]').type("secret_sauce");
    cy.get('[data-test="login-button"]').click();

    // Lands on the dashboard / inventory page.
    cy.url().should("include", "/inventory.html");
    cy.get(".title").should("have.text", "Products");
    cy.get(".inventory_list").should("be.visible");
  });

  it("Login Test 2: an incorrect password shows an error message", () => {
    cy.get('[data-test="username"]').type("standard_user");
    cy.get('[data-test="password"]').type("wrong_password");
    cy.get('[data-test="login-button"]').click();

    cy.get('[data-test="error"]')
      .should("be.visible")
      .and("contain.text", "Username and password do not match");
    cy.url().should("not.include", "/inventory.html");
  });

  it("Login Test 3: empty fields show a validation message", () => {
    // Leave both fields empty and click login.
    cy.get('[data-test="login-button"]').click();

    cy.get('[data-test="error"]')
      .should("be.visible")
      .and("contain.text", "Username is required");
  });
});
