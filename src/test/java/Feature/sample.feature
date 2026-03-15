Feature: Flipkart Automation

  @SmokeTest
  Scenario Outline: Login to Flipkart
    Given User is on Flipkart login page
    When User enters "<username>" and "<password>"
    Then User should be logged in successfully

    Examples:
      | username          | password   |
      | test@example.com  | pass123    |
      | user2@example.com | pass456    |

  @SmokeTest
  Scenario Outline: Add product to cart on Flipkart
    Given User is logged in to Flipkart
    When User searches for "<product>"
    And User adds the product to cart
    Then Product should be added to cart

    Examples:
      | product     |
      | iPhone 14   |
      | Samsung TV  |
