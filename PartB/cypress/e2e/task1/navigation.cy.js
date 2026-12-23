// Part B - Task 1: Navigation tests

// A small local helper so we are logged in before navigating.
// (Task 2 replaces this with a proper custom command, cy.login.)
function login() {
  cy.visit('/');
  cy.get('[data-test="username"]').type('standard_user');
  cy.get('[data-test="password"]').type('secret_sauce');
  cy.get('[data-test="login-button"]').click();
  cy.url().should('include', 'inventory.html');
}

describe('Task 1 - Navigation', () => {

  // Navigation Test 1: click a link (the cart) and check the correct page opens.
  it('opens the cart page from the cart link', () => {
    login();
    cy.get('.shopping_cart_link').click();

    cy.url().should('include', 'cart.html');
    cy.get('.title').should('have.text', 'Your Cart');
  });

  // Navigation Test 2: visit two pages in sequence, each with the right heading.
  it('visits the products page then a product detail page', () => {
    login();

    // Page 1 - products list
    cy.get('.title').should('have.text', 'Products');

    // Page 2 - a product's detail page
    cy.get('.inventory_item_name').first().click();
    cy.url().should('include', 'inventory-item.html');
    cy.get('.inventory_details_name').should('be.visible');
  });
});
