package AuthenticationTechniques;

import static io.restassured.RestAssured.given;

import org.testng.annotations.Test;

public class Outh2 {
	@Test
	public void verify() {
		
		given().auth().oauth2("token123")
		.when().get("https://httpbin.org/bearer")
		
		.then().log().all();
	}
}
