describe('Navigation tests', () => {
  it('Navigation Test 1: cart link opens the cart page', () => {
    cy.visit('/')
    cy.get('[data-test="username"]').type('standard_user')
    cy.get('[data-test="password"]').type('secret_sauce')
    cy.get('[data-test="login-button"]').click()

    cy.get('[data-test="shopping-cart-link"]').click()
    cy.url().should('include', '/cart.html')
    cy.get('[data-test="title"]').should('have.text', 'Your Cart')
  })

  it('Navigation Test 2: visit two pages one after the other', () => {
    cy.visit('/')
    cy.get('[data-test="username"]').type('standard_user')
    cy.get('[data-test="password"]').type('secret_sauce')
    cy.get('[data-test="login-button"]').click()

    // first page: products list
    cy.url().should('include', '/inventory.html')
    cy.get('[data-test="title"]').should('have.text', 'Products')

    // second page: details of one product
    cy.contains('[data-test="inventory-item-name"]', 'Sauce Labs Backpack').click()
    cy.url().should('include', '/inventory-item.html')
    cy.get('[data-test="inventory-item-name"]').should('have.text', 'Sauce Labs Backpack')
    cy.get('[data-test="back-to-products"]').should('be.visible')
  })
})
