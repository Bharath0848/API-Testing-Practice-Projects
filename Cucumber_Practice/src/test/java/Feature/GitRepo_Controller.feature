Feature: GitHub Repo Controller

Background:
  Given Set the base url for github
  And the request has been authorized via token

Scenario Outline: Perform full CRUD operation on GitHub repository

  # -------- CREATE --------
  Given the user with repo details name "<name>" and des "<description>"
  When the user sent POST request to "/user/repos"
  Then the response status code should be 201
  And the response should contain repo name "<name>"

  # -------- READ --------
  When the user sent GET request to "/repos/{username}/<name>"
  Then the response status code should be 200
  And the response should contain repo name "<name>"

  # -------- UPDATE --------
  Given update repo with new description "<updated_description>"
  When the user sent PATCH request to "/repos/{username}/<name>"
  Then the response status code should be 200
  And the response should contain updated description "<updated_description>"

  # -------- DELETE --------
  When the user sent DELETE request to "/repos/{username}/<name>"
  Then the response status code should be 204

Examples:
| name     | description | updated_description |
| Repo_10 | repo1       | updated_repo1       |
| Repo_20  | repo2       | updated_repo2       |