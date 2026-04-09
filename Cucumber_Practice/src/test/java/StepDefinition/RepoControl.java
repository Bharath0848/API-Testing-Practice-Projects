//package StepDefinition;
//
//import static org.hamcrest.Matchers.*;
//
//import POJO_Class.Repo_POJO;
//import io.cucumber.java.en.And;
//import io.cucumber.java.en.Given;
//import io.cucumber.java.en.Then;
//import io.cucumber.java.en.When;
//
//import io.restassured.RestAssured;
//import io.restassured.http.ContentType;
//import io.restassured.response.Response;
//import io.restassured.specification.RequestSpecification;
//
//public class RepoControl {
//
//    RequestSpecification req;
//    Response res;
//    Repo_POJO rp;
//
//    String repoName;   
//    String username = "Bharath0848"; 
//
//    @Given("Set the base url for github")
//    public void set() {
//        RestAssured.baseURI = "https://api.github.com";
//    }
//
//    @Given("the user with repo details name {string} and des {string}")
//    public void setBody(String name, String description) {
//        rp = new Repo_POJO();
//        rp.setName(name);
//        rp.setDescription(description);
//        repoName = name;
//    }
//
//    @And("the request has been authorized via token")
//    public void setAuthorization() {
//        req = RestAssured.given()
//                .header("Authorization", "Bearer "YOUR_TOKEN_HERE""); 
//    }
//
//    
//    @When("the user sent POST request to {string}")
//    public void sendPost(String end) {
//        res = req.contentType(ContentType.JSON)
//                .body(rp)
//                .when()
//                .post(end);
//
//        res.then().log().all();
//    }
//
//    
//    @When("the user sent GET request to {string}")
//    public void sendGet(String end) {
//        String finalEnd = end.replace("{username}", username)
//                             .replace("<name>", repoName);
//
//        res = req.when().get(finalEnd);
//        res.then().log().all();
//    }
//
//    
//    @Given("update repo with new description {string}")
//    public void updateRepo(String updatedDes) {
//        rp = new Repo_POJO();
//        rp.setName(repoName);
//        rp.setDescription(updatedDes);
//    }
//
//    @When("the user sent PATCH request to {string}")
//    public void sendPatch(String end) {
//        String finalEnd = end.replace("{username}", username)
//                             .replace("<name>", repoName);
//
//        res = req.contentType(ContentType.JSON)
//                .body(rp)
//                .when()
//                .patch(finalEnd);
//
//        res.then().log().all();
//    }
//
//    // ---------------- DELETE ----------------
//    @When("the user sent DELETE request to {string}")
//    public void sendDelete(String end) {
//        String finalEnd = end.replace("{username}", username)
//                             .replace("<name>", repoName);
//
//        res = req.when().delete(finalEnd);
//        res.then().log().all();
//    }
//
//    
//    @Then("the response status code should be {int}")
//    public void validateStatus(int code) {
//        res.then().assertThat().statusCode(code);
//    }
//
//    @Then("the response should contain repo name {string}")
//    public void validateName(String name) {
//        res.then().assertThat().body("name", equalTo(name));
//    }
//
//    @Then("the response should contain updated description {string}")
//    public void validateDesc(String desc) {
//        res.then().assertThat().body("description", equalTo(desc));
//    }
//}