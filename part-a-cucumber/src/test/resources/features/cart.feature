Feature: Shopping cart
  As a customer of the online shop
  I want to add items to my cart and see what I have to pay
  So that I know the total before I check out

  The shop sells Pen $2, Notebook $5, Backpack $40 and Headphones $60.
  A customer can have at most 10 of any one item. Shipping is $5,
  but it is free when the subtotal after discount is $50 or more.

  Background:
    Given an empty cart

  @smoke
  Scenario: Add one item to the cart
    When the customer adds 1 "Pen"
    Then the cart contains 1 "Pen"
    And the subtotal is $2.00

  @smoke
  Scenario: Adding the same item twice increases its quantity
    When the customer adds 2 "Notebook"
    And the customer adds 3 "Notebook"
    Then the cart contains 5 "Notebook"
    And the subtotal is $25.00

  @regression
  Scenario: Remove an item from the cart
    Given the customer has added 1 "Backpack"
    And the customer has added 2 "Pen"
    When the customer removes "Backpack"
    Then the cart contains 2 "Pen"
    But the cart does not contain "Backpack"

  @smoke
  Scenario: An empty cart costs nothing
    Then the cart is empty
    And the total is $0.00

  @regression
  Scenario: Subtotal of mixed items
    When the customer adds these items
      | item       | quantity |
      | Pen        | 3        |
      | Notebook   | 2        |
      | Headphones | 1        |
    Then the subtotal is $76.00

  @regression
  Scenario: Shipping is charged on a small order
    When the customer adds 2 "Notebook"
    Then the shipping is $5.00
    And the total is $15.00

  @regression
  Scenario: Shipping is free on a big order
    When the customer adds 1 "Headphones"
    Then the shipping is $0.00
    And the total is $60.00

  @negative
  Scenario: Quantity of zero is refused
    When the customer tries to add 0 "Pen"
    Then the error "Quantity must be at least 1" is shown
    And the cart is empty

  @negative
  Scenario: An eleventh unit of the same item is refused
    Given the customer has added 10 "Pen"
    When the customer tries to add 1 "Pen"
    Then the error "Maximum 10 of any one item" is shown
    And the cart contains 10 "Pen"

  @negative
  Scenario: A removed item is no longer in the cart
    Given the customer has added 1 "Notebook"
    When the customer removes "Notebook"
    Then the cart does not contain "Notebook"
    And the cart is empty

  @negative
  Scenario: An invalid discount code is refused
    Given the customer has added 1 "Backpack"
    When the customer applies the discount code "FREE50"
    Then the error "Invalid code" is shown
    And the total is $45.00

  @regression
  Scenario Outline: Discount codes and the free shipping limit
    Given the customer has added <pens> "Pen", <notebooks> "Notebook" and <backpacks> "Backpack"
    When the customer applies the discount code "<code>"
    Then the subtotal after discount is <discounted>
    And the shipping is <shipping>
    And the total is <total>

    Examples:
      | pens | notebooks | backpacks | code    | discounted | shipping | total   |
      | 1    | 1         | 1         | SAVE10  | $42.30     | $5.00    | $47.30  |
      | 2    | 3         | 2         | SAVE20  | $99.00     | $0.00    | $99.00  |
      | 5    | 2         | 2         | SAVE20  | $80.00     | $0.00    | $80.00  |
      | 1    | 1         | 1         | WELCOME | $47.00     | $5.00    | $52.00  |
      | 5    | 1         | 1         | SAVE10  | $49.50     | $5.00    | $54.50  |
      | 3    | 2         | 1         | SAVE10  | $50.40     | $0.00    | $50.40  |
