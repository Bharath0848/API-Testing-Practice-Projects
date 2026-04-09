Feature: DataTable Repo CRUD

Background:
  Given the base URI is set for GitHub API
  And the request is authorized

Scenario: Perform full CRUD using DataTable

# -------- CREATE --------
Given the user provides repo details
| name     | description |
| Repo_48  | repo1       |
When the user sends POST request to "/user/repos"
Then the response status code should be 201

# -------- GET --------
When the user sends GET request to "/repos/{username}/Repo_10"
Then the response status code should be 200

# -------- UPDATE --------
Given the user updates repo details
| name     | description     |
| Repo_10  | updated_repo    |
When the user sends PATCH request to "/repos/{username}/Repo_10"
Then the response status code should be 200

# -------- DELETE --------
When the user sends DELETE request to "/repos/{username}/Repo_10"
Then the response status code should be 204