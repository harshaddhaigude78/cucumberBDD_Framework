Feature: Flipkart API Validation

  @APITest
  Scenario: Validate public API response
    Given API endpoint is "https://jsonplaceholder.typicode.com"
    When User sends GET request to "/posts/1"
    Then Response status should be 200
    And Response should contain "id"
