Feature: to test add place api
@AddPlace 
Scenario Outline: To test the Add place API in mpas of Google
Given Set the Payload with "<name>" "<website>" 
When  place api is hit with "AddPlace" and method "POST"
Then I want to assert "status" as "OK"
Then I want to assert "scope" as "APP"
And I want to validate "<name>" when api hit with "GetPlace"

Examples:
|name|website|
|Rahul|http://rahulshettyacademy.com|

@DeletePlace
Scenario: To test the delete place api
Given Set the Payload with delete data
When  place api is hit with "DeletePlace" and method "POST"
Then I want to assert "status" as "OK"