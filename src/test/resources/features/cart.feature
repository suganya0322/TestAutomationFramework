@cart
Feature: Shopping Cart

  @buyproducts
  Scenario Outline: Buy products and verify cart
    Given I am on the home page
    When I buy <qty1> "<product1>", <qty2> "<product2>", and <qty3> "<product3>"
    And I go to the cart page
    Then the subtotal for each product should be correct
    And the price for each product should be correct
    And the total should be the sum of the subtotals

    Examples:
      | qty1 | product1      | qty2 | product2      | qty3 | product3      |
      | 2    | Stuffed Frog  | 5    | Fluffy Bunny  | 3    | Valentine Bear|
