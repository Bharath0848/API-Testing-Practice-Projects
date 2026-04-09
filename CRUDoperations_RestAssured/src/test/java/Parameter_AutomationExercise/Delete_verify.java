package Parameter_AutomationExercise;

import java.util.HashMap;

import org.testng.annotations.Test;

import io.restassured.RestAssured;

public class Delete_verify {
	@Test
	public void verify() {
		
		
		RestAssured.given()
		
		.when().delete(" https://automationexercise.com/api/verifyLogin")
		.then().log().all();
	}
}
