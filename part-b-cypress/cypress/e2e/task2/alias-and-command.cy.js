describe('Alias and custom command', () => {
  beforeEach(() => {
    cy.visit('/')
  })

  it('uses an alias for the username field', () => {
    cy.get('[data-test="username"]').as('usernameField')
    cy.get('@usernameField').type('locked_out_user')
    cy.get('[data-test="password"]').type('secret_sauce')
    cy.get('[data-test="login-button"]').click()
    cy.get('[data-test="error"]').should('contain', 'this user has been locked out')

    // use the alias again to check the field still has the value
    cy.get('@usernameField').should('have.value', 'locked_out_user')
  })

  it('logs in with the custom login command', () => {
    cy.login('standard_user', 'secret_sauce')
    cy.url().should('include', '/inventory.html')
    cy.get('[data-test="title"]').should('have.text', 'Products')
  })
})
