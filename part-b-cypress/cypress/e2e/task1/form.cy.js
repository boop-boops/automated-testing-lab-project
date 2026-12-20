describe('Form test', () => {
  it('Form Test 1: fill the checkout form and place the order', () => {
    cy.visit('/')
    cy.get('[data-test="username"]').type('standard_user')
    cy.get('[data-test="password"]').type('secret_sauce')
    cy.get('[data-test="login-button"]').click()

    // add a product and go to checkout
    cy.get('[data-test="add-to-cart-sauce-labs-backpack"]').click()
    cy.get('[data-test="shopping-cart-badge"]').should('have.text', '1')
    cy.get('[data-test="shopping-cart-link"]').click()
    cy.get('[data-test="checkout"]').click()

    // fill the form and submit it
    cy.get('[data-test="firstName"]').type('Ammar')
    cy.get('[data-test="lastName"]').type('Hassan')
    cy.get('[data-test="postalCode"]').type('54000')
    cy.get('[data-test="continue"]').click()
    cy.get('[data-test="title"]').should('have.text', 'Checkout: Overview')

    cy.get('[data-test="finish"]').click()
    cy.get('[data-test="complete-header"]').should('have.text', 'Thank you for your order!')
  })
})
