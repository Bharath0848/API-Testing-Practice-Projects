package Parameters;

import org.testng.annotations.Test;

import io.restassured.RestAssured;

public class QueryParameter {
   @Test
   public void getPetByQuery() {
	   RestAssured.given().queryParam("status","available")
		
		.when().get("https://petstore.swagger.io/v2/pet/findByStatus")
		
		.then().log().all();
   }
}
