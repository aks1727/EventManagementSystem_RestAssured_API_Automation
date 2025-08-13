Feature: To validate the OnlineVegStore API endpoints with the given requests for valid data

  Scenario: To validate the POST Add Customer  request
    Given Enter the base URI and POST Add Customer request
    When Validate the POST response
    Then Log the POST results

  Scenario: To validate the GET View Customer List  request
    Given Enter the base URI and GET View Customer list request
    When Validate the GET by ID response
    Then Log the GET by ID results

  Scenario: To validate the GET View Customer by Id request
    Given Enter the base URI and GET View Customer by Id request "1001"
    When Validate the GET by Class response
    Then Log the GET by Class results

  Scenario: To validate the GET View Customer by Mobile request
    Given Enter the base URI and GET View Customer by Mobile request "3214567890"
    When Validate the GET List response
    Then Log the GET List results

  Scenario: To validate the DELETE Customer request
    Given Enter the base URI and DELETE Customer request "1001"
    When Validate the DELETE response
    Then Log the DELETE results
  
