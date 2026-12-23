Feature: Discount codes, shipping and data-driven checkout
  As an online shopper
  I want discount codes and shipping applied by the rules
  So that my final total is always correct

  Background:
    Given an empty cart

  @regression
  Scenario Outline: Totals reflect the discount code and the shipping rule
    When the customer buys <pens> pens, <notebooks> notebooks, <backpacks> backpacks and <headphones> headphones
    And I apply the code <code>
    Then shipping should be $<shipping>
    And the total should be $<total>

    Examples:
      | pens | notebooks | backpacks | headphones | code   | shipping | total |
      | 0    | 0         | 0         | 1          | SAVE10 | 0        | 54    |
      | 0    | 10        | 0         | 0          | SAVE10 | 5        | 50    |
      | 0    | 1         | 0         | 0          | SAVE10 | 5        | 9.5   |
      | 0    | 0         | 1         | 0          | SAVE10 | 5        | 41    |
      | 2    | 3         | 2         | 0          | SAVE20 | 0        | 99    |
      | 0    | 0         | 1         | 1          | SAVE20 | 0        | 80    |

  @smoke
  Scenario: SAVE20 only applies once the subtotal reaches $100
    When the customer buys 0 pens, 0 notebooks, 1 backpacks and 1 headphones
    And I apply the code SAVE20
    Then the discounted subtotal should be $80
    And shipping should be free
    And the total should be $80

  @regression
  Scenario: Add several items at once from a data table
    When the customer adds these items:
      | item     | quantity |
      | Pen      | 3        |
      | Notebook | 2        |
      | Backpack | 1        |
    Then the cart should contain 3 "Pen"
    And the subtotal should be 56.0 dollars

  # --- Expected errors: all three business error rules (task 2G) ---------------

  @negative
  Scenario: A quantity below one is rejected
    When I try to add 0 "Notebook"
    Then it should fail with "Quantity must be at least 1"

  @negative
  Scenario: Exceeding the per-item limit is rejected
    Given the cart contains 10 "Headphones"
    When I try to add 1 "Headphones"
    Then it should fail with "Cannot have more than 10 of any item"

  @negative
  Scenario: An unknown discount code is rejected
    Given the cart contains 1 "Backpack"
    When I try to apply the code "FREESTUFF"
    Then it should fail with "Invalid code"
