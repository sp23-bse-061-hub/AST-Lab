const { defineConfig } = require('cypress');

module.exports = defineConfig({
  e2e: {
    // Every cy.visit('/') starts here, so tests stay short and readable.
    baseUrl: 'https://www.saucedemo.com',
    setupNodeEvents(on, config) {
      return config;
    },
  },
});
