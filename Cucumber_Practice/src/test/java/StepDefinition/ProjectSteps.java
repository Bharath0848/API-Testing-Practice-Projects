//package StepDefinition;
//
//import static org.hamcrest.Matchers.*;
//
//import POJO_Class.Project_POJO;
//import io.cucumber.java.en.*;
//import io.restassured.RestAssured;
//import io.restassured.http.ContentType;
//import io.restassured.response.Response;
//
//public class ProjectSteps {
//	 Project_POJO pm;
//    Response res;
//    String projectId;
//    String requestBody;
//
//    @Given("Base URI is set for Ninza HRM")
//    public void setURI() {
//        RestAssured.baseURI = "http://49.249.28.218:8091";
//    }
//
//    @Given("user has project details with createdBy {string}, projectName {string}, status {string} and teamSize {int}")
//    public void createBody(String createdBy, String projectName, String status, int teamSize) {
//
//       pm=new Project_POJO();
//       pm.setCreatedBy(createdBy);
//       pm.setProjectName(projectName);
//       pm.setStatus(status);
//       pm.setTeamSize(teamSize);
//    }
//
//    @When("user sends POST request to {string}")
//    public void sendPost(String endpoint) {
//
//        res = RestAssured
//                .given()
//                .contentType(ContentType.JSON)
//                .body(pm)
//                .when()
//                .post(endpoint);
//
//        projectId = res.jsonPath().getString("projectId");
//        System.out.println("Project ID: " + projectId);
//    }
//
//    @Then("status code should be {int}")
//    public void validateStatus(int code) {
//        res.then().statusCode(code);
//    }
//
//    @When("user sends GET request to {string}")
//    public void sendGet(String endpoint) {
//
//        res = RestAssured
//                .given()
//                .pathParam("projectId", projectId)
//                .when()
//                .get(endpoint);
//    }
//
//    @Then("project details should be displayed")
//    public void validateProjectDetails() {
//        res.then().body("projectId", notNullValue());
//    }
//
//    @Given("user updates project with projectName {string}, status {string} and teamSize {int}")
//    public void updateBody(String projectName, String status, int teamSize) {
//
//      pm =new Project_POJO();
//        pm.setProjectName(projectName);
//        pm.setStatus(status);
//        pm.setTeamSize(teamSize);
//    }
//
//    @When("user sends PUT request to {string}")
//    public void sendPut(String endpoint) {
//
//        res = RestAssured
//                .given()
//                .contentType(ContentType.JSON)
//                .pathParam("projectId", projectId)
//                .body(pm)
//                .when()
//                .put(endpoint);
//    }
//
//    @When("user sends DELETE request to {string}")
//    public void sendDelete(String endpoint) {
//
//        res = RestAssured
//                .given()
//                .pathParam("projectId", projectId)
//                .when()
//                .delete(endpoint);
//    }
//}