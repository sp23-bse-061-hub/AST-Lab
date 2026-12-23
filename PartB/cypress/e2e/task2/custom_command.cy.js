// Part B - Task 2: Custom command usage.
// cy.login() is defined in cypress/support/commands.js and used here instead of
// repeating the username/password/submit steps by hand.

describe('Task 2 - Custom command', () => {

  it('logs in using the custom command', () => {
    cy.login();
    cy.get('.title').should('have.text', 'Products');
  });

  it('logs in as a different user by passing arguments', () => {
    cy.login('problem_user', 'secret_sauce');
    cy.url().should('include', 'inventory.html');
  });
});
