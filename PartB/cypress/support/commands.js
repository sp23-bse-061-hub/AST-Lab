// Task 2: a reusable custom command.
//
// Instead of repeating the visit/type/type/click steps in every test, call
// cy.login(). It uses the standard valid user by default, but you can pass a
// different username/password to log in as someone else.
Cypress.Commands.add('login', (username = 'standard_user', password = 'secret_sauce') => {
  cy.visit('/');
  cy.get('[data-test="username"]').type(username);
  cy.get('[data-test="password"]').type(password);
  cy.get('[data-test="login-button"]').click();
  cy.url().should('include', 'inventory.html');
});
