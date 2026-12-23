// Part B - Task 1: Login tests
// Each test uses cy.visit(), cy.get() and cy.should() at minimum.

describe('Task 1 - Login', () => {

  // Login Test 1: valid credentials land on the products (inventory) page.
  it('logs in with a valid username and password', () => {
    cy.visit('/');
    cy.get('[data-test="username"]').type('standard_user');
    cy.get('[data-test="password"]').type('secret_sauce');
    cy.get('[data-test="login-button"]').click();

    cy.url().should('include', 'inventory.html');
    cy.get('.title').should('have.text', 'Products');
  });

  // Login Test 2: a wrong password shows an error message.
  it('shows an error for an incorrect password', () => {
    cy.visit('/');
    cy.get('[data-test="username"]').type('standard_user');
    cy.get('[data-test="password"]').type('wrong_password');
    cy.get('[data-test="login-button"]').click();

    cy.get('[data-test="error"]')
      .should('be.visible')
      .and('contain.text', 'do not match');
  });

  // Login Test 3: empty fields show a validation message.
  it('shows a validation message when both fields are empty', () => {
    cy.visit('/');
    cy.get('[data-test="login-button"]').click();

    cy.get('[data-test="error"]')
      .should('be.visible')
      .and('contain.text', 'Username is required');
  });
});
