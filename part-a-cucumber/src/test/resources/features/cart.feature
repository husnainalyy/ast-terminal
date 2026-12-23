Feature: Shopping cart basics
  As an online shopper
  I want items, totals and shipping to behave predictably
  So that I am always charged the correct amount

  Background:
    Given an empty cart

  @smoke
  Scenario: Add one item to the cart
    When I add 1 "Pen"
    Then the cart should contain 1 "Pen"
    And the subtotal should be 2.0 dollars

  @regression
  Scenario: Adding the same item again increases its quantity
    Given the cart contains 2 "Pen"
    When I add 3 "Pen"
    Then the cart should contain 5 "Pen"
    And the subtotal should be 10.0 dollars

  @regression
  Scenario: Remove an item from the cart
    Given the cart contains 1 "Notebook"
    And the cart contains 1 "Pen"
    When I remove "Notebook"
    Then the cart should contain 1 "Pen"
    But "Notebook" should not be in the cart

  @smoke
  Scenario: An empty cart costs nothing
    Then the cart should be empty
    And the total should be $0

  @regression
  Scenario: Subtotal of a mix of items
    When I add 2 "Pen"
    And I add 1 "Notebook"
    And I add 1 "Backpack"
    Then the subtotal should be 49.0 dollars

  @smoke
  Scenario: Shipping is charged on a small order
    When I add 1 "Notebook"
    Then the discounted subtotal should be $5
    And shipping should be $5
    And the total should be $10

  @regression
  Scenario: Shipping is free on a large enough order
    When I add 2 "Backpack"
    Then the discounted subtotal should be $80
    And shipping should be free
    And the total should be $80

  @negative
  Scenario: A quantity of zero is refused
    When I try to add 0 "Pen"
    Then it should fail with "Quantity must be at least 1"
    And the cart should be empty

  @negative
  Scenario: Adding an eleventh unit is refused
    Given the cart contains 10 "Pen"
    When I try to add 1 "Pen"
    Then it should fail with "Cannot have more than 10 of any item"
    And the cart should contain 10 "Pen"

  @negative
  Scenario: A removed item no longer appears in the cart
    Given the cart contains 1 "Notebook"
    When I remove "Notebook"
    Then "Notebook" should not be in the cart
    And the cart should be empty
