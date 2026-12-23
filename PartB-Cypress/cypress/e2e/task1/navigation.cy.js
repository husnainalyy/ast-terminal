/// <reference types="cypress" />

// Task 1 — Navigation tests. Logs in first, then moves around the app.
describe("Task 1 - Navigation", () => {
  beforeEach(() => {
    cy.visit("/");
    cy.login("standard_user", "secret_sauce");
    cy.url().should("include", "/inventory.html");
  });

  // Navigation Test 1: click a menu link and assert the correct page opens.
  it("opens the cart page from the cart link", () => {
    cy.get(".shopping_cart_link").click();

    cy.url().should("include", "/cart.html");
    cy.get(".title").should("have.text", "Your Cart");
  });

  // Navigation Test 2: visit two pages in sequence, assert each heading.
  it("navigates through inventory and cart in sequence", () => {
    // Page 1 — inventory
    cy.get(".title").should("have.text", "Products");

    // Page 2 — cart
    cy.get(".shopping_cart_link").click();
    cy.url().should("include", "/cart.html");
    cy.get(".title").should("have.text", "Your Cart");

    // Back to page 1 via the "Continue Shopping" control
    cy.get('[data-test="continue-shopping"]').click();
    cy.url().should("include", "/inventory.html");
    cy.get(".title").should("have.text", "Products");
  });
});
