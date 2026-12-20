# Part B: Cypress End to End Testing

Cypress tests for https://www.saucedemo.com (a demo shopping site with login, products, cart and checkout).

Versions used: Node 24, Cypress 16.6.0.

## How to run

1. Install Node.js (npm comes with it).
2. Open a terminal in the `part-b-cypress` folder and run `npm install`.
3. Run the tests:

```
npm test              (all tests, headless)
npm run test:task1    (Task 1 only)
npm run test:task2    (Task 2 only)
npm run open          (opens the Cypress app)
```

The base URL is set in `cypress.config.js`, so the tests use `cy.visit('/')`.

## Task 1: UI test suite

Files are in `cypress/e2e/task1`:

- login.cy.js: Login Test 1 (valid login opens the Products page), Login Test 2 (wrong password shows an error), Login Test 3 (empty fields show "Username is required")
- navigation.cy.js: Navigation Test 1 (cart link opens Your Cart), Navigation Test 2 (products page, then a product details page)
- form.cy.js: Form Test 1 (fills the checkout form and checks "Thank you for your order!")

## Task 2: Assertions, aliases and custom commands

Files are in `cypress/e2e/task2`:

- assertions.cy.js: be.visible, have.text, have.attr and a negative assertion with not.exist
- alias-and-command.cy.js: an alias with `.as('usernameField')` and the custom command `cy.login(username, password)`

The custom command is in `cypress/support/commands.js`. Both files use `beforeEach()` to visit the login page.

## What I found difficult

The hardest part was Navigation Test 2. My first version logged in and then used `cy.visit('/cart.html')`, but Cypress failed with a 404 error. I found out that saucedemo is a single page app, so pages like the cart are only created inside the app and do not exist on the server. I solved it by moving between the pages with the links in the app, for example clicking a product name to open its details page, and using `cy.visit()` only for the first page. After this change all six Task 1 tests passed.

## Screenshots

1. screenshots/1-task1-tests-passing.png: Task 1, 6 of 6 passing
2. screenshots/2-task2-tests-passing.png: Task 2, 6 of 6 passing
