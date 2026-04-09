//package StepDefinition;
//
//
//import io.cucumber.java.en.Given;
//import io.cucumber.java.en.Then;
//import io.cucumber.java.en.When;
//import io.restassured.RestAssured;
//import io.restassured.http.ContentType;
//import io.restassured.response.Response;
//
//public class Activity_Controller {
//	 Response res;
//	 String reqBody;
//	 
//	 
//	 @Given("Base URI is set for Fake REST API")
//	    public void setURI() {
//	        RestAssured.baseURI = "https://fakerestapi.azurewebsites.net";
//	    }
//	
//	 
//	 @Given("user with Activity details with id {int} and title {string} and date {string} and completed {string}")
//	 public void setBody(int id,String title,String date,String comp) {
//		 boolean completed = Boolean.parseBoolean(comp);
//		 reqBody = "{\n" +
//		          "  \"id\": " + id + ",\n" +
//		          "  \"title\": \"" + title + "\",\n" +
//		          "  \"dueDate\": \"" + date + "\",\n" +
//		          "  \"completed\": " + completed + "\n" +
//		          "}";
//	 }
//	 
//	 @When("user sends POST request to activity {string}")
//	 public void sendReq(String endpoint) {
//		res= RestAssured.given().contentType(ContentType.JSON).body(reqBody)
//		 .when().post(endpoint);
//	 }
//	 
//	 @Then("status code should be {int}")
//	 public void val_status(int code) {
//		 res.then().statusCode(200);
//	 }
//	 
//	 @When("user sends GET request to {string} with {int}")
//	 public void getact(String endpoint,int id) {
//		res= RestAssured.given().pathParam("id",id).when().get(endpoint);
//	 }
//	 
//	 @When("user sends PUT request to {string} with {int}")
//	 public void putReq(String endpoint,int id) {
//		 res= RestAssured.given().pathParam("id",id).when().get(endpoint);
//	 }
//	 
//	 @When("user sends DELETE request to {string} with {int}")
//	 public void delReq(String endpoint,int id) {
//		 res= RestAssured.given().pathParam("id",id).when().get(endpoint);
//	 }
//	 
//}
