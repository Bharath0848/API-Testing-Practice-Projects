//package StepDefinition;
//
//import POJO_Class.Employee_POJO;
//import io.cucumber.java.en.*;
//import io.restassured.RestAssured;
//import io.restassured.http.ContentType;
//import io.restassured.response.Response;
//
//import static org.hamcrest.Matchers.*;
//
//public class EmployeeControl {
//
//    Response res;
//    Employee_POJO ep;
//    String empId;   
//
//  
//    @Given("base URI is set for NinzaHRM")
//    public void setBaseUri() {
//        RestAssured.baseURI = "http://49.249.28.218:8091";
//    }
//
//   
//    @Given("user has employee details with {string}, {string}, {string}, {string}, {int}, {string}, {string}, {string}, {string}")
//    public void createBody(String des, String dob, String email, String name,
//                           int exp, String mno, String proj, String role, String username) {
//
//        ep = new Employee_POJO();
//
//        ep.setDesignation(des);
//        ep.setDob(dob);
//        ep.setEmail(email);
//        ep.setEmpName(name);
//        ep.setExperience(exp);
//        ep.setMobileNo(mno);
//        ep.setProject(proj);
//        ep.setRole(role);
//        ep.setUsername(username);
//    }
//
//    
//    @When("user sends POST request to {string}")
//    public void sendPostRequest(String endpoint) {
//
//        res = RestAssured
//                .given()
//                .contentType(ContentType.JSON)
//                .body(ep)
//                .when()
//                .post(endpoint);
//
//        res.prettyPrint();
//        empId = res.jsonPath().getString("employeeId");
//        System.out.println("Employee ID: " + empId);
//    }
//
//   
//    @Then("response status code should be {int}")
//    public void validateStatusCode(int expectedCode) {
//        res.then().assertThat().statusCode(expectedCode);
//    }
//
//    
//    @And("response should contain employee name {string}")
//    public void verifyEmployeeName(String exp) {
//    	    
//        res.then().assertThat().body("employeeName", equalTo(exp));
//    }
//
//   
//    @And("response should contain employee email {string}")
//    public void verifyEmployeeEmail(String expectedEmail) {
//        res.then().assertThat().body("email", equalTo(expectedEmail));
//    }
//
//   
//    @When("user sends GET request to {string}")
//    public void sendGetRequest(String endpoint) {
//
//        res = RestAssured
//                .given()
//                .pathParam("empId", empId)
//                .when()
//                .get(endpoint);
//
//        res.prettyPrint();
//    }
//
//   
//    @Given("user updates employee name to {string}")
//    public void updateName(String newName) {
//        ep.setEmpName(newName);
//    }
//
//  
//    @When("user sends PUT request to {string}")
//    public void sendPutRequest(String endpoint) {
//
//        res = RestAssured
//                .given()
//                .contentType(ContentType.JSON)
//                .pathParam("employeeId", empId)
//                .body(ep)
//                .when()
//                .put(endpoint);
//
//        res.prettyPrint();
//    }
//
//    // ✅ DELETE
//    @When("user sends DELETE request to {string}")
//    public void sendDeleteRequest(String endpoint) {
//
//        res = RestAssured
//                .given()
//                .pathParam("empId", empId)
//                .when()
//                .delete(endpoint);
//
//        res.prettyPrint();
//    }
//}