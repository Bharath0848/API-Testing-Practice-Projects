package AuthenticationTechniques;

import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;

public class Airport_Authorization {
@Test
	public void verify() {
		given().auth().basic("test@airportgap.com","airportgappassword")
		
		
		.when().post("https://airportgap.com/api/tokens")
		
		.then().log().all();
}
}
