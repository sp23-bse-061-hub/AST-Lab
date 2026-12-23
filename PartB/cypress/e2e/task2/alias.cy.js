// Part B - Task 2: Alias practice.

describe('Task 2 - Aliases', () => {

  beforeEach(() => {
    cy.login();
  });

  // Save an element with .as('alias'), then reuse it with cy.get('@alias').
  it('saves the title as an alias and reuses it', () => {
    cy.get('.title').as('pageTitle');

    cy.get('@pageTitle').should('have.text', 'Products');
    cy.get('@pageTitle').should('be.visible');
  });
});
