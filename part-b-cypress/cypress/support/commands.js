// Custom Cypress commands (Task 2).
//
// A reusable login() command so specs don't repeat the username / password /
// submit sequence. Default credentials are the SauceDemo standard user.

Cypress.Commands.add("login", (username = "standard_user", password = "secret_sauce") => {
  cy.visit("/");
  cy.get('[data-test="username"]').clear().type(username);
  cy.get('[data-test="password"]').clear().type(password);
  cy.get('[data-test="login-button"]').click();
});
