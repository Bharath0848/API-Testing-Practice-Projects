Feature: DataTable Multiple Repo CRUD

Scenario: Perform full CRUD using multiple DataTable

# CREATE
Given the user provides repo details
| name    | description |
| Repo_V  | repo1       |
| Repo_K  | repo2       |

# GET
When the user sends GET request for all repos

# UPDATE
Given the user updates repo details
| description  |
| updated_repo |
When the user sends PATCH request for all repos

# DELETE
When the user sends DELETE request for all repos