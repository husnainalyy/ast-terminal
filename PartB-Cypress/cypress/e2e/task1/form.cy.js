/// <reference types="cypress" />

// Task 1 — Form test. Fills the checkout information form and submits it.
describe("Task 1 - Form", () => {
  beforeEach(() => {
    cy.visit("/");
    cy.login("standard_user", "secret_sauce");
  });

  // Form Test 1: complete the checkout form and assert the overview page.
  it("submits the checkout form and reaches the overview page", () => {
    // Add an item and open the cart
    cy.get('[data-test="add-to-cart-sauce-labs-backpack"]').click();
    cy.get(".shopping_cart_link").click();
    cy.get('[data-test="checkout"]').click();

    // Fill the form
    cy.get("#first-name").type("Husnain");
    cy.get("#last-name").type("Ali");
    cy.get("#postal-code").type("54000");
    cy.get('[data-test="continue"]').click();

    // Assert the result
    cy.url().should("include", "/checkout-step-two.html");
    cy.get(".title").should("have.text", "Checkout: Overview");
    cy.get(".cart_item").should("have.length", 1);
  });
});
