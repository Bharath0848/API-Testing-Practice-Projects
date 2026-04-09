Feature:
CRUD Operation on Fake REST Api

Background:
  Given Base URI is set for Fake REST API

Scenario Outline:
CRUD on Activity Module 

Given user with Activity details with id <id> and title "<title>" and date "<date>" and completed "<comp>"
When user sends POST request to activity "/api/v1/Activities"
Then status code should be 200


When user sends GET request to "/api/v1/Activities/{id}" with <id>
Then status code should be 200

Given user with Activity details with id <id> and title "<title>" and date "<date>" and completed "false"
When user sends PUT request to "/api/v1/Activities/{id}" with <id>
Then status code should be 200


When user sends DELETE request to "/api/v1/Activities/{id}" with <id>
Then status code should be 200


Examples: 
|id|title|date|comp|
|11|act11|2026-03-24T07:29:01.531Z|true|
|12|act12|2026-03-24T07:29:01.531Z|true|
|13|act13|2026-03-24T07:29:01.531Z|true|


