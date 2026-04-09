package Parameter_AutomationExercise;

import org.testng.annotations.Test;

import io.restassured.RestAssured;

public class SearchProduct_Without {
	@Test
	public void search() {
	RestAssured.given()
		
		.when().post("https://automationexercise.com/api/searchProduct")
		.then().log().all();
		}
	}

