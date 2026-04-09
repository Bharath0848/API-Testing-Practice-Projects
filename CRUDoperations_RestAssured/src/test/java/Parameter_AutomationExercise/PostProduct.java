package Parameter_AutomationExercise;

import org.testng.annotations.Test;

import io.restassured.RestAssured;

public class PostProduct {
	@Test
    public void addProduct() {
		RestAssured.given()
		
		.when().post("https://automationexercise.com/api/productsList")
		.then().log().all();
		}
	}

