package CRUD_usingTestNG;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;

public class CreateEmp {
	@Test
	 public void create_Emp() {

	        RestAssured.given()
	        .contentType(ContentType.JSON)
	        .body("{\r\n"
	                + "  \"id\": 1,\r\n"
	                + "  \"category\": {\r\n"
	                + "    \"id\": 0,\r\n"
	                + "    \"name\": \"pet112\"\r\n"
	                + "  },\r\n"
	                + "  \"name\": \"doggie\",\r\n"
	                + "  \"photoUrls\": [\"string\"],\r\n"
	                + "  \"tags\": [{\"id\": 0,\"name\": \"string\"}],\r\n"
	                + "  \"status\": \"available\"\r\n"
	                + "}")

	        .when()
	        .post("https://petstore.swagger.io/v2/pet")

	        .then()
	        .statusCode(200)
	        .log().all();
	    }
}
