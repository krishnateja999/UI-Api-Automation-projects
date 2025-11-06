Feature: validate Post Request Api from Beeceptor

Scenario: verify valid Post Request Api
Given user have Post request
When user send request Post Api
Then user should see 200 as status code
And user Should verify customer info, payment and product information in response