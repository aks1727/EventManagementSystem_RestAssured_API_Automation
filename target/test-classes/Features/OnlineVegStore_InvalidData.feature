Feature: To validate the OnlineVegStore API endpoints with the given requests for INVALID DATA

  Scenario: To validate the POST Add Customer  request for invalid data
    Given Enter the base URI and POST Add Customer request for invalid data
    When Validate the POST response invalid data
    Then Log the POST results

  
  Scenario: To validate the GET View Customer by Id request for invalid id
    Given Enter the base URI and GET View Customer by Id request "11"
    When Validate the GET by Class response
    Then Log the GET by Class results

  Scenario: To validate the GET View Customer by Mobile request for invalid mobile number
    Given Enter the base URI and GET View Customer by Mobile request "0123456789"
    When Validate the GET List response
    Then Log the GET List results

  Scenario: To validate the DELETE Customer request for invalid user id
    Given Enter the base URI and DELETE Customer request "-1"
    When Validate the DELETE response for invalid data
    Then Log the DELETE results
  
