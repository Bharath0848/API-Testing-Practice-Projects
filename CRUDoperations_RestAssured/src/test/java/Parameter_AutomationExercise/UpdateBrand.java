package Parameter_AutomationExercise;

import org.testng.annotations.Test;

import io.restassured.RestAssured;

public class UpdateBrand {
@Test
public void putBrand() {
RestAssured.given()
	
	.when().put("https://automationexercise.com/api/brandsList")
	.then().log().all();
	}
}

