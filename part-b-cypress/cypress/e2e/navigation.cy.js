/// <reference types="cypress" />

// Task 1 - Navigation tests (2 cases).
// Uses the custom cy.login() command so each test starts logged in.

describe("SauceDemo - Navigation", () => {
  beforeEach(() => {
    cy.login(); // logs in as standard_user and lands on /inventory.html
  });

  it("Navigation Test 1: clicking the cart link opens the cart page", () => {
    cy.get(".shopping_cart_link").click();

    cy.url().should("include", "/cart.html");
    cy.get(".title").should("have.text", "Your Cart");
  });

  it("Navigation Test 2: visiting two pages in sequence shows the correct heading on each", () => {
    // Page 1: inventory
    cy.get(".title").should("have.text", "Products");

    // Page 2: open a product's detail page
    cy.get(".inventory_item_name").first().click();
    cy.url().should("include", "/inventory-item.html");
    cy.get(".inventory_details_name").should("be.visible");

    // Back to the inventory page via the "Back to products" button
    cy.get('[data-test="back-to-products"]').click();
    cy.url().should("include", "/inventory.html");
    cy.get(".title").should("have.text", "Products");
  });
});
