package Parameters;

import org.testng.annotations.Test;

import io.restassured.RestAssured;

public class UpdatePet {
	@Test
    public void updatePet_Form() {
    	
		RestAssured.given().pathParam("petId",888888888).formParams("name", "ghost08","status","unavailable")		
		
		.when().post("https://petstore.swagger.io/v2/pet/{petId}")
		
		.then().log().all();
    	
    }
}
