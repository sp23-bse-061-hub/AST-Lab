# Part B - Cypress E2E Testing (CSE482)

End-to-end tests written with **Cypress** against the practice site
**https://www.saucedemo.com**. Covers Part B Task 1 and Task 2.

## Requirements

- **Node.js** 18 or newer  (check with `node --version`)
- npm (comes with Node.js)

## Setup

From this folder (the one with `package.json`):

```bash
npm install
```

This downloads Cypress the first time (it may take a minute).

## How to run the tests

Open the interactive Cypress runner (watch tests run in a real browser):

```bash
npx cypress open
```
Then choose **E2E Testing** -> a browser -> click any spec to run it.

Or run everything headless in the terminal (good for a screenshot):

```bash
npx cypress run
```

## Project structure

```
PartB/
├── package.json
├── cypress.config.js            baseUrl = https://www.saucedemo.com
├── README.md
└── cypress
    ├── e2e
    │   ├── task1
    │   │   ├── login.cy.js        3 login tests
    │   │   ├── navigation.cy.js   2 navigation tests
    │   │   └── form.cy.js         1 form test
    │   └── task2
    │       ├── assertions.cy.js   3 assertion types + beforeEach
    │       ├── negative.cy.js     not.exist assertion
    │       ├── alias.cy.js        .as() / cy.get('@alias')
    │       └── custom_command.cy.js  uses cy.login()
    └── support
        ├── commands.js            the custom cy.login() command
        └── e2e.js                 loads commands.js
```

## Login details used (saucedemo)

- Valid user: `standard_user` / `secret_sauce`
- The tests also use `problem_user` (same password) to show logging in as a
  different user.

## Task 1 - what each test does

- **login.cy.js** - valid login lands on Products; wrong password shows an
  error; empty fields show "Username is required".
- **navigation.cy.js** - opens the Cart page from the cart link; visits the
  Products page then a product detail page.
- **form.cy.js** - uses the sort dropdown (low-to-high) and asserts the
  cheapest item ("Sauce Labs Onesie") is first.

## Task 2 - what each test does

- **assertions.cy.js** - `be.visible`, `have.text`, `have.attr` on three
  different elements, with a `beforeEach` that logs in.
- **negative.cy.js** - asserts the error message does `not.exist` after login.
- **alias.cy.js** - saves the title with `.as('pageTitle')` and reuses it.
- **custom_command.cy.js** - uses the `cy.login()` custom command.

## Task 2 - one thing I found difficult (4-6 sentences)

> The hardest part was realising that saucedemo redirects to `inventory.html`
> only after a successful login, so my navigation tests kept failing because
> they ran before the page had changed. I fixed it by adding
> `cy.url().should('include', 'inventory.html')` at the end of the login steps,
> which makes Cypress wait for the products page before moving on. Turning those
> repeated login steps into a single `cy.login()` custom command also made the
> Task 2 specs much shorter and easier to read. Using a `beforeEach` hook to run
> `cy.login()` before every test removed a lot of duplicated code. Overall the
> biggest lesson was letting Cypress wait on assertions instead of assuming the
> page was ready.

*(Replace the paragraph above with your own words before submitting.)*
