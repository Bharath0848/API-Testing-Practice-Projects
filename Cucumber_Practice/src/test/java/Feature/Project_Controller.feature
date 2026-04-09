Feature: CRUD operation on Ninza HRM Project

Background:
  Given Base URI is set for Ninza HRM

# -------- CREATE --------
Scenario Outline: Add a new project
  Given user has project details with createdBy "<createdBy>", projectName "<name>", status "<status>" and teamSize <teamSize>
  When user sends POST request to "/addProject"
  Then status code should be 201

# -------- READ --------

  When user sends GET request to "/project/{projectId}"
  Then project details should be displayed
  And status code should be 200

# -------- UPDATE --------

  Given user updates project with projectName "<name>", status "OnGoing" and teamSize <teamSize>
  When user sends PUT request to "/project/{projectId}"
  Then status code should be 200

# -------- DELETE --------

  When user sends DELETE request to "/project/{projectId}"
  Then status code should be 204
  
Examples:
|createdBy|name|status|teamSize|
|Stud120|Proj120|Created|0|
|Stud130|Proj130|Created|0|
|Stud140|Proj140|Created|0|
|Stud150|Proj150|Created|0|
|Stud160|Proj160|Created|0|
