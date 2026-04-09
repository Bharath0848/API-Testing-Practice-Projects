package Parameter_AutomationExercise;

import org.testng.annotations.Test;

import io.restassured.RestAssured;

public class GetTheUser {
	@Test
	public void getUser() {
		RestAssured.given().formParam("email","arish123@gmail.com")
		.when().get("https://automationexercise.com/api/getUserDetailByEmail")
		.then().log().all();
	}

}
