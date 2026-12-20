describe('Assertion practice on the login page', () => {
  beforeEach(() => {
    cy.visit('/')
  })

  it('login button is visible', () => {
    cy.get('[data-test="login-button"]').should('be.visible')
  })

  it('logo has the right text', () => {
    cy.get('.login_logo').should('have.text', 'Swag Labs')
  })

  it('password field has the right placeholder', () => {
    cy.get('[data-test="password"]').should('have.attr', 'placeholder', 'Password')
  })

  it('negative: no error message before trying to log in', () => {
    cy.get('[data-test="error"]').should('not.exist')
  })
})
