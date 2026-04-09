package AuthenticationTechniques;

import static io.restassured.RestAssured.given;

import org.testng.annotations.Test;

public class Bearer {
	@Test
	public void verify() {
		
		given().header("Authorization","Bearer token123")
		
		.when().get("https://httpbin.org/bearer")
		
		.then().log().all();
		
		
		
	}
}
