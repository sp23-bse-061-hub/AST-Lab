Feature: Shopping cart - discounts, data tables and errors
  Data-driven checks for discount codes, shipping boundaries and error rules.

  # 2A + 2D: a fresh empty cart before each scenario.
  # (The @Before hook also creates one; the Background makes it explicit.)
  Background:
    Given an empty cart

  # 2B: add several items in one step from a DataTable (read with asMaps()).
  @smoke
  Scenario: Add several items from a table
    When I add these items:
      | item       | quantity |
      | Pen        | 3        |
      | Notebook   | 2        |
      | Headphones | 1        |
    Then the subtotal is $76

  # 2A: one Scenario Outline covering discount codes and the $50 shipping
  # boundary. The $ values use the custom {money} type (2C).
  # Note: an exact $99 subtotal is not reachable from this catalogue, so $98 is
  # used as the "just below $100" case for the SAVE20 boundary.
  @regression
  Scenario Outline: Discount codes and shipping boundary
    When I add <qty1> <item1>
    And I add <qty2> <item2>
    Then the discounted subtotal with code "<code>" is <subtotal>
    And the shipping for code "<code>" is <shipping>

    Examples:
      | item1      | qty1 | item2      | qty2 | code   | subtotal | shipping |
      | Pen        | 1    | Notebook   | 1    | SAVE10 | $6.30    | $5.00    |
      | Notebook   | 2    | Backpack   | 1    | NONE   | $50.00   | $0.00    |
      | Notebook   | 1    | Backpack   | 1    | NONE   | $45.00   | $5.00    |
      | Pen        | 9    | Backpack   | 2    | SAVE20 | $98.00   | $0.00    |
      | Backpack   | 1    | Headphones | 1    | SAVE20 | $80.00   | $0.00    |
      | Headphones | 1    | Backpack   | 1    | SAVE10 | $90.00   | $0.00    |

  # 2G: the three error rules, checked through the shared World.
  @negative
  Scenario: Quantity below one is rejected
    When I add 0 Pen
    Then the error message is "Quantity must be at least 1"

  @negative
  Scenario: More than ten of one item is rejected
    When I add 10 Pen
    And I add 1 Pen
    Then the error message is "Maximum 10 of any one item"

  @negative
  Scenario: An unknown discount code is rejected
    When I add 1 Notebook
    And I apply code "BADCODE"
    Then the error message is "Invalid code"
