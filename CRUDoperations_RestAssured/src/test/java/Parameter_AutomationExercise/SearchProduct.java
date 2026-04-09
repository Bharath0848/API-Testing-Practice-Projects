package Parameter_AutomationExercise;

import org.testng.annotations.Test;

import io.restassured.RestAssured;

public class SearchProduct {
@Test
public void search() {
RestAssured.given().formParam("search_product","top")
	
	.when().post("https://automationexercise.com/api/searchProduct")
	.then().log().all();
	}
}
