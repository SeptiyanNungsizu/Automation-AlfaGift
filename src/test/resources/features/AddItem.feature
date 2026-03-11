Feature: Add item to cart

  Scenario: Search and add cat food to cart
    Given user is on the Alfagift dashboard page
    When user searches for product "makanan kucing" in search bar
    And user selects search suggestion "makanan kucing"
    And user adds product to cart
    Then user clicks the cart icon to verify products

