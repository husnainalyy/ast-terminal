Feature: Shopping Cart
  As an online shopper
  I want to add items, apply discount codes and see shipping
  So that I know exactly what I will pay at checkout

  # Catalogue: Pen $2, Notebook $5, Backpack $40, Headphones $60 (max 10 of any one item)

  Background:
    Given an empty cart

  # ---------- Task 1B: positive scenarios ----------

  @smoke
  Scenario: Add one item to the cart
    When the customer adds 1 "Pen"
    Then the cart has 1 "Pen"
    And the subtotal is $2

  @regression
  Scenario: Adding the same item twice increases its quantity
    When the customer adds 2 "Notebook"
    And the customer adds another 3 "Notebook"
    Then the cart has 5 "Notebook"
    And the subtotal is $25

  @regression
  Scenario: Remove an item from the cart
    Given the cart contains 1 "Backpack"
    When the customer removes "Backpack"
    Then the cart is empty
    But the cart does not contain "Backpack"

  @smoke
  Scenario: An empty cart has a subtotal of zero
    Then the subtotal is $0
    And the cart is empty

  @regression
  Scenario: Subtotal of a mix of items
    When the customer adds 2 "Pen"
    And the customer adds 1 "Backpack"
    And the customer adds 1 "Notebook"
    Then the subtotal is $49

  @smoke
  Scenario: Shipping is charged below the free threshold
    When the customer adds 2 "Pen"
    And the customer adds 1 "Backpack"
    And the customer adds 1 "Notebook"
    Then the discounted subtotal is $49
    And the shipping is $5

  @regression
  Scenario: Shipping is free at or above the threshold
    When the customer adds 1 "Headphones"
    Then the discounted subtotal is $60
    And the shipping is $0

  # ---------- Task 1E: negative scenarios ----------

  @negative
  Scenario: A quantity of zero is refused
    When the customer adds 0 "Pen"
    Then the action is refused with "Quantity must be at least 1"
    And the cart is empty

  @negative
  Scenario: An eleventh unit of an item is refused
    Given the cart contains 10 "Pen"
    When the customer adds another 1 "Pen"
    Then the action is refused with "Cannot have more than 10 of any item"
    And the cart has 10 "Pen"

  @negative
  Scenario: A removed item no longer appears in the cart
    Given the cart contains 3 "Notebook"
    When the customer removes "Notebook"
    Then the cart does not contain "Notebook"

  # ---------- Task 2B: data table ----------

  @regression
  Scenario: Add several items at once from a table
    When the customer adds these items:
      | item       | quantity |
      | Pen        | 3        |
      | Notebook   | 2        |
      | Headphones | 1        |
    Then the cart has 3 "Pen"
    And the cart has 2 "Notebook"
    And the cart has 1 "Headphones"
    And the subtotal is $76

  # ---------- Task 2A: scenario outline (discount codes + $50 shipping boundary) ----------

  @regression
  Scenario Outline: Discount codes and the shipping boundary
    Given the cart has <pen> pens, <note> notebooks, <back> backpacks and <head> headphones
    When the customer checks out with code "<code>"
    Then the outcome is "<outcome>"

    Examples:
      | pen | note | back | head | code   | outcome                                     |
      | 0   | 0    | 0    | 1    | SAVE10 | $54.00                                      |
      | 0   | 0    | 1    | 1    | SAVE20 | $80.00                                      |
      | 2   | 7    | 0    | 1    | SAVE20 | SAVE20 requires a subtotal of at least $100  |
      | 0   | 1    | 0    | 0    | FOO    | Invalid code                                |
      | 0   | 2    | 1    | 0    | NONE   | $50.00                                      |
      | 0   | 8    | 0    | 0    | NONE   | $45.00                                      |
