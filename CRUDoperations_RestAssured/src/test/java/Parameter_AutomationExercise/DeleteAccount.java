package Parameter_AutomationExercise;

import org.testng.annotations.Test;

import io.restassured.RestAssured;

public class DeleteAccount {
@Test
public void delete() {
	RestAssured.given().formParam("email","arish123@gmail.com").formParam("password","Arish@123")
	
	.when().delete(" https://automationexercise.com/api/deleteAccount")
	
	.then().log().all();
	}
}
