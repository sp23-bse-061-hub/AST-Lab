// Part B - Task 2: Assertion practice + beforeEach hook.

describe('Task 2 - Assertions', () => {

  // beforeEach: log in before every test so we do not repeat it each time.
  beforeEach(() => {
    cy.login();
  });

  // Assertion 1 - be.visible (targets the header logo)
  it('checks the logo is visible', () => {
    cy.get('.app_logo').should('be.visible');
  });

  // Assertion 2 - have.text (targets the page title)
  it('checks the page title text', () => {
    cy.get('.title').should('have.text', 'Products');
  });

  // Assertion 3 - have.attr (targets the sort dropdown)
  it('checks the sort dropdown attribute', () => {
    cy.get('[data-test="product-sort-container"]')
      .should('have.attr', 'data-test', 'product-sort-container');
  });
});
