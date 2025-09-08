Feature: Purchase flow on SauceDemo

  Scenario: Complete purchase of a single product and logout
    Given user is on the SauceDemo login page
    When user logs in with valid credentials
    Then products page should be displayed
    When user adds "Sauce Labs Backpack" to the cart
    And user navigates to the cart
    Then "Sauce Labs Backpack" should be present in the cart
    When user proceeds to checkout
    And user enters checkout details "Ram" "Singh" "12345"
    And user continues checkout
    Then "Sauce Labs Backpack" should be displayed in the checkout overview
    When user finishes the order
    Then order confirmation should be displayed
    And user goes back home and logs out
