Feature:
Add Ninza 


Background:
Given Set the uri
Scenario: Add multiple projects

Given user has project details
  | createdBy | name   | status  | teamSize |
  | Stud120   | Proj120| Created | 0        |
  | Stud130   | Proj130| Created | 0        |


When user sends POST request to "/addProject"
Then status code should be 201