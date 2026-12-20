# Part B: Cypress End to End Testing

Cypress tests for **https://www.saucedemo.com** (a demo shopping site with a login page, products, cart and checkout).

Versions I used: Node 24, Cypress 16.6.0.

## How to run

1. Install Node.js (it comes with npm).
2. Open a terminal in the `part-b-cypress` folder and install the packages:

```
npm install
```

3. Run the tests:

| Command | What it runs |
|---|---|
| `npm test` | All tests (Task 1 and Task 2) in headless mode |
| `npm run test:task1` | Only the Task 1 tests |
| `npm run test:task2` | Only the Task 2 tests |
| `npm run open` | Opens the Cypress app so the tests can be watched in the browser |

The base URL is set in `cypress.config.js`, so the tests use `cy.visit('/')`.

## Folder structure

```
cypress/
  e2e/
    task1/
      login.cy.js
      navigation.cy.js
      form.cy.js
    task2/
      assertions.cy.js
      alias-and-command.cy.js
  support/
    commands.js
    e2e.js
cypress.config.js
screenshots/
```

## Task 1: UI test suite

| Test | File | What it checks |
|---|---|---|
| Login Test 1 | `login.cy.js` | Valid username and password open the products page (URL has `/inventory.html`, title is "Products") |
| Login Test 2 | `login.cy.js` | Wrong password shows the error "Username and password do not match" |
| Login Test 3 | `login.cy.js` | Empty fields show "Username is required" |
| Navigation Test 1 | `navigation.cy.js` | The cart link opens the cart page (URL has `/cart.html`, title is "Your Cart") |
| Navigation Test 2 | `navigation.cy.js` | Products page, then a product details page, checking the heading of each |
| Form Test 1 | `form.cy.js` | Fills the checkout form, submits it and checks "Thank you for your order!" |

Every test uses `cy.visit()`, `cy.get()` and `.should()`.

## Task 2: Assertions, aliases and custom commands

| Exercise | Where |
|---|---|
| `be.visible` on the login button | `assertions.cy.js` |
| `have.text` on the logo ("Swag Labs") | `assertions.cy.js` |
| `have.attr` on the password field placeholder | `assertions.cy.js` |
| Negative assertion: the error message does not exist before login (`not.exist`) | `assertions.cy.js` |
| Alias: the username field saved with `.as('usernameField')` and used again with `cy.get('@usernameField')` | `alias-and-command.cy.js` |
| Custom command `cy.login(username, password)` in `cypress/support/commands.js` | used in `alias-and-command.cy.js` |
| `beforeEach()` that runs `cy.visit('/')` before every test | both Task 2 files |

Run Task 2 with `npm run test:task2`.

### What I found difficult

The hardest part was Navigation Test 2. My first version logged in and then used `cy.visit('/cart.html')`, but Cypress failed with a 404 error. I found out that saucedemo is a single page app, so pages like the cart are only created inside the app and do not exist on the server. I solved it by moving between the pages with the links in the app, for example clicking a product name to open its details page, and using `cy.visit()` only for the first page. After this change all six Task 1 tests passed.

## Screenshots

1. `screenshots/1-task1-tests-passing.png`: Task 1, 6 of 6 passing
2. `screenshots/2-task2-tests-passing.png`: Task 2, 6 of 6 passing
