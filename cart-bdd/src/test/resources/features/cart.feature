Feature: Shopping cart
  As a shopper
  I want a cart that totals items, applies discounts and charges shipping
  So that I pay the correct amount

  # ---------- Task 1B: six positive scenarios, one behaviour each ----------

  Scenario: Add one item
    Given an empty cart
    When I add 1 Notebook
    Then the cart has 1 Notebook
    And the subtotal is $5

  Scenario: Adding the same item twice increases its quantity
    Given an empty cart
    When I add 1 Pen
    And I add 2 Pen
    Then the cart has 3 Pen
    And the subtotal is $6

  Scenario: Remove an item
    Given an empty cart
    When I add 1 Backpack
    And I remove Backpack
    Then the cart has 0 Backpack
    And the subtotal is $0

  Scenario: An empty cart totals zero
    Given an empty cart
    Then the subtotal is $0

  Scenario: Subtotal of mixed items
    Given an empty cart
    When I add 2 Pen
    And I add 1 Backpack
    Then the subtotal is $44

  Scenario: Shipping is charged on a small order
    Given an empty cart
    When I add 1 Notebook
    Then the shipping is $5

  # ---------- Task 1E: three negative scenarios (something refused or absent) ----------

  Scenario: Quantity of zero is rejected
    Given an empty cart
    When I add 0 Pen
    Then the error message is "Quantity must be at least 1"

  Scenario: An eleventh unit is rejected
    Given an empty cart
    When I add 10 Pen
    And I add 1 Pen
    Then the error message is "Maximum 10 of any one item"

  Scenario: A removed item no longer appears in the cart
    Given an empty cart
    When I add 1 Backpack
    And I remove Backpack
    Then the cart has 0 Backpack
