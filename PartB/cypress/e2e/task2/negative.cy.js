// Part B - Task 2: Negative assertion.

describe('Task 2 - Negative assertion', () => {

  beforeEach(() => {
    cy.login();
  });

  // After a successful login there should be NO error message on the page.
  it('confirms no error message exists on the products page', () => {
    cy.get('[data-test="error"]').should('not.exist');
  });
});
