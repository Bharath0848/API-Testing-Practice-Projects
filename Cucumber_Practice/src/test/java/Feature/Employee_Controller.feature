Feature: Employee Controller in Ninza HRM

Background:
  Given base URI is set for NinzaHRM

Scenario Outline: Perform full CRUD operations on Employee

  #  CREATE
  Given user has employee details with "<des>", "<dob>", "<email>", "<name>", <exp>, "<mno>", "<proj>", "<role>", "<username>"
  When user sends POST request to "/employees"
  Then response status code should be 201
  And response should contain employee name "<name>"
 
  And response should contain employee email "<email>"

  # GET
  When user sends GET request to "/employees/{empId}"
  Then response status code should be 200


  #  UPDATE
  Given user updates employee name to "<newName>"
  When user sends PUT request to "/employee/{employeeId}"
  Then response status code should be 200

  #  DELETE
  When user sends DELETE request to "/employee/{empId}"
  Then response status code should be 204

Examples:
  | des       | dob        | email           | name  | exp | mno        | proj           | role  | username |newName |
  | Testing   | 01/04/2005 | abc@gmail.com   | EMP011 | 2   | 2345678909 | NH_PROJ_1306   | QA    | emp912|emp601|
  | Developer | 05/05/2004 | afgr@gmail.com  | EMP022 | 3   | 2346678876 | NH_PROJ_1306   | Java  | emp912|emp701|
  | Manager   | 04/02/2001 | arfv@gmail.com  | EMP033 | 5   | 9995678909 | NH_PROJ_1306   | HR    | emp924|emp801|
  | Devops    | 03/04/2005 | dec@gmail.com   | EMP044 | 5   | 4343478909 | NH_PROJ_1306   | Git   | emp923|emp901|