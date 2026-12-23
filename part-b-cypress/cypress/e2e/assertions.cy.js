/// <reference types="cypress" />

// Task 2 - Assertion practice.
// Three different assertion types, each targeting a DIFFERENT element,
// plus one negative assertion.

describe("SauceDemo - Assertion types", () => {
  beforeEach(() => {
    cy.login(); // start logged in on the inventory page
  });

  it("asserts an element is visible (be.visible)", () => {
    cy.get(".inventory_list").should("be.visible");
  });

  it("asserts exact text content (have.text)", () => {
    cy.get(".title").should("have.text", "Products");
  });

  it("asserts an attribute exists (have.attr)", () => {
    // A product image on the inventory page carries a src attribute.
    cy.get(".inventory_item_img img").first().should("have.attr", "src");
  });

  it("negative assertion: no error banner exists after a successful login", () => {
    cy.get('[data-test="error"]').should("not.exist");
  });
});
