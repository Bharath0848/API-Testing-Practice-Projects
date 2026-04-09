//package StepDefinition;
//
//import java.util.*;
//
//import POJO_Class.Repo_POJO;
//import io.cucumber.datatable.DataTable;
//import io.cucumber.java.en.*;
//
//import io.restassured.RestAssured;
//import io.restassured.http.ContentType;
//import io.restassured.response.Response;
//
//public class DataTable_Multiple {
//
//    Response res;
//    String username = "Bharath0848";
//
//    List<String> repoNames = new ArrayList<>();
//    String updatedDesc;
//
//    String baseURI = "https://api.github.com";
//    String token = "Bearer "YOUR_TOKEN_HERE""; 
//
//    // -------- CREATE --------
//    @Given("the user provides repo details")
//    public void repoDetails(DataTable dataTable) {
//
//        List<Map<String, String>> data = dataTable.asMaps();
//
//        for (Map<String, String> row : data) {
//
//            String repoName = row.get("name") ;.
//            
//            repoNames.add(repoName);
//
//            Repo_POJO rp = new Repo_POJO();
//            rp.setName(repoName);
//            rp.setDescription(row.get("description"));
//
//            res = RestAssured
//                    .given()
//                    .baseUri(baseURI)
//                    .header("Authorization", token)
//                    .contentType(ContentType.JSON)
//                    .body(rp)
//                    .when()
//                    .post("/user/repos");
//
//            res.then().statusCode(201);
//        }
//    }
//
//    // -------- GET --------
//    @When("the user sends GET request for all repos")
//    public void getAllRepos() {
//
//        for (String repo : repoNames) {
//
//            res = RestAssured
//                    .given()
//                    .baseUri(baseURI)
//                    .header("Authorization", token)
//                    .when()
//                    .get("/repos/" + username + "/" + repo);
//
//            res.then().statusCode(200);
//        }
//    }
//
//    // -------- UPDATE --------
//    @Given("the user updates repo details")
//    public void updateDetails(DataTable dataTable) {
//
//        List<Map<String, String>> data = dataTable.asMaps();
//        updatedDesc = data.get(0).get("description") + "hi";
//    }
//
//    @When("the user sends PATCH request for all repos")
//    public void patchAllRepos() throws InterruptedException {
//
//     
//        Thread.sleep(2000);
//
//        for (String repo : repoNames) {
//
//            Repo_POJO rp = new Repo_POJO();
//            rp.setDescription(updatedDesc);
//
//            res = RestAssured
//                    .given()
//                    .baseUri(baseURI)
//                    .header("Authorization", token)
//                    .contentType(ContentType.JSON)
//                    .body(rp)
//                    .when()
//                    .patch("/repos/" + username + "/" + repo);
//
//            res.then().statusCode(200);
//        }
//    }
//
//    // -------- DELETE --------
//    @When("the user sends DELETE request for all repos")
//    public void deleteAllRepos() {
//
//        for (String repo : repoNames) {
//
//            res = RestAssured
//                    .given()
//                    .baseUri(baseURI)
//                    .header("Authorization", token)
//                    .when()
//                    .delete("/repos/" + username + "/" + repo);
//
//            res.then().statusCode(204);
//        }
//    }
//}