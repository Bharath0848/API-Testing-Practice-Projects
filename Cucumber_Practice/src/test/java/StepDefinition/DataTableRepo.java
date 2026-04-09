//package StepDefinition;
//
//import java.util.List;
//import java.util.Map;
//
//import POJO_Class.Repo_POJO;
//import io.cucumber.datatable.DataTable;
//import io.cucumber.java.en.*;
//
//import io.restassured.RestAssured;
//import io.restassured.http.ContentType;
//import io.restassured.response.Response;
//import io.restassured.specification.RequestSpecification;
//
//public class DataTableRepo {
//
//    RequestSpecification req;
//    Response res;
//    Repo_POJO rp;
//
//    String username = "Bharath0848"; 
//
//    // -------- BACKGROUND --------
//    @Given("the base URI is set for GitHub API")
//    public void setBaseURI() {
//        req = RestAssured.given()
//                .baseUri("https://api.github.com");
//    }
//
//    @And("the request is authorized")
//    public void authorize() {
//        req.header("Authorization", "Bearer "YOUR_TOKEN_HERE"")
//           .contentType(ContentType.JSON);
//    }
//
//    // -------- CREATE --------
//    @Given("the user provides repo details")
//    public void repoDetails(DataTable dataTable) {
//        List<Map<String, String>> data = dataTable.asMaps();
//
//        rp = new Repo_POJO();
//        rp.setName(data.get(0).get("name"));
//        rp.setDescription(data.get(0).get("description"));
//    }
//
//    @When("the user sends POST request to {string}")
//    public void postRequest(String endpoint) {
//        res = req.body(rp).post(endpoint);
//    }
//
//    // -------- GET --------
//    @When("the user sends GET request to {string}")
//    public void getRequest(String endpoint) {
//        endpoint = endpoint.replace("{username}", username);
//        res = req.get(endpoint);
//    }
//
//    // -------- UPDATE --------
//    @Given("the user updates repo details")
//    public void updateDetails(DataTable dataTable) {
//        List<Map<String, String>> data = dataTable.asMaps();
//
//        rp = new Repo_POJO();
//        rp.setName(data.get(0).get("name"));
//        rp.setDescription(data.get(0).get("description"));
//    }
//
//    @When("the user sends PATCH request to {string}")
//    public void patchRequest(String endpoint) {
//        endpoint = endpoint.replace("{username}", username);
//        res = req.body(rp).patch(endpoint);
//    }
//
//    // -------- DELETE --------
//    @When("the user sends DELETE request to {string}")
//    public void deleteRequest(String endpoint) {
//        endpoint = endpoint.replace("{username}", username);
//        res = req.delete(endpoint);
//    }
//
//    // -------- VALIDATION --------
//    @Then("the response status code should be {int}")
//    public void validateStatusCode(int code) {
//        res.then().statusCode(code);
//    }
//}