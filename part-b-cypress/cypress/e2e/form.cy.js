/// <reference types="cypress" />

// Task 1 - Form test (1 case).
// Fills the checkout information form and asserts the order overview appears.

describe("SauceDemo - Checkout form", () => {
  beforeEach(() => {
    cy.login();
  });

  it("Form Test 1: completing the checkout form reaches the overview page", () => {
    // Add an item and go to the cart.
    cy.get('[data-test="add-to-cart-sauce-labs-backpack"]').click();
    cy.get(".shopping_cart_link").click();
    cy.url().should("include", "/cart.html");

    // Start checkout and fill the form.
    cy.get('[data-test="checkout"]').click();
    cy.get('[data-test="firstName"]').type("Husnain");
    cy.get('[data-test="lastName"]').type("Ali");
    cy.get('[data-test="postalCode"]').type("54000");
    cy.get('[data-test="continue"]').click();

    // Assert the result: the order overview page is shown with a summary total.
    cy.url().should("include", "/checkout-step-two.html");
    cy.get(".title").should("have.text", "Checkout: Overview");
    cy.get(".summary_total_label").should("be.visible").and("contain.text", "Total:");
  });
});
