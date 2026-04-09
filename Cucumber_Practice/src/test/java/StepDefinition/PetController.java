//package StepDefinition;
//
//import static org.hamcrest.Matchers.*;
//
//import io.cucumber.java.en.*;
//import io.restassured.RestAssured;
//import io.restassured.http.ContentType;
//import io.restassured.response.Response;
//import io.restassured.specification.RequestSpecification;
//
//public class PetController {
//
//    Response res;
//    RequestSpecification req;
//    int id;
//
//    // ---------- BASE URI ----------
//    @Given("Base URI is set for petStore")
//    public void setURI() {
//        RestAssured.baseURI = "https://petstore.swagger.io/v2";
//    }
//
//    // ---------- CREATE ----------
//    @Given("user has pet details with id {int}, name {string}, status {string}")
//    public void createbody(int id, String name, String status) {
//
//        String body = "{ \"id\": " + id + ", " +
//                "\"name\": \"" + name + "\", " +
//                "\"status\": \"" + status + "\" }";
//
//        req = RestAssured.given().contentType(ContentType.JSON).body(body);
//    }
//
//    @When("user sends POST request to {string}")
//    public void sendPost(String endpoint) {
//        res = req.when().post(endpoint);
//    }
//
//    @Then("status code should be {int}")
//    public void validateStatus(int code) {
//        res.then().statusCode(code);
//    }
//
//    // ---------- GET ----------
//    @Given("user has a valid pet {int}")
//    public void getPet(int petid) {
//        id = petid;
//    }
//
//    @When("user sends GET request to {string}")
//    public void getreq(String endpoint) {
//        res = RestAssured.given()
//                .pathParam("petId", id)
//                .when().get(endpoint);
//    }
//
//    @Then("pet details should be displayed")
//    public void pet_details() {
//        res.then().body("id", is(id));
//    }
//
//    // ---------- UPDATE ----------
//    @Given("user updates pet with id {int}, name {string}, status {string}")
//    public void updbody(int id, String name, String status) {
//
//        String body = "{ \"id\": " + id + ", " +
//                "\"name\": \"" + name + "\", " +
//                "\"status\": \"" + status + "\" }";
//
//        req = RestAssured.given().contentType(ContentType.JSON).body(body);
//    }
//
//    @When("user sends PUT request to {string}")
//    public void updateReq(String endpoint) {
//        res = req.when().put(endpoint);
//    }
//
//    // ---------- DELETE ----------
//    @Given("user has a pet id {int}")
//    public void delPet(int petid) {
//        id = petid;
//    }
//
//    @When("user sends DELETE request to {string}")
//    public void delreq(String endpoint) {
//        res = RestAssured.given()
//                .pathParam("petId", id)
//                .when().delete(endpoint);
//    }
//}