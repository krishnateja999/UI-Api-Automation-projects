Feature: validate Get Api request from beeceptor.

  Scenario: verify Get Api request and check the response fields
    Given user have the Api endpoint
    When user sends Get Api request
    Then user should see 200 response code
    And user should verify the fields "path", "ip" and all headers in the response
