package Parameter_AutomationExercise;

import java.util.HashMap;

import org.testng.annotations.Test;

import io.restassured.RestAssured;

public class UpdateUser {
	@Test
	  public void updateUser() {
		  

		RestAssured.given()

		.formParam("name","ArishDivya")
		.formParam("email","arish123@gmail.com")
		.formParam("password","Arish@123")
		.formParam("title","Mr")
		.formParam("firstname","Arish")
		.formParam("lastname","Divya12")

		.when()
		.put("https://automationexercise.com/api/updateAccount")

		.then()
		.log().all();
		  
	  }
	  
}
