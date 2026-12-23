// Part B - Task 1: Form test

function login() {
  cy.visit('/');
  cy.get('[data-test="username"]').type('standard_user');
  cy.get('[data-test="password"]').type('secret_sauce');
  cy.get('[data-test="login-button"]').click();
  cy.url().should('include', 'inventory.html');
}

describe('Task 1 - Form', () => {

  // Form Test 1: use the sort dropdown (a form control) and assert the result
  // updates - sorting by price low-to-high puts the cheapest item first.
  it('sorts products low-to-high and shows the cheapest item first', () => {
    login();

    cy.get('[data-test="product-sort-container"]').select('lohi');

    cy.get('.inventory_item_name').first()
      .should('have.text', 'Sauce Labs Onesie');
  });
});
