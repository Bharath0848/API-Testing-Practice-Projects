package Parameter_AutomationExercise;

import java.util.HashMap;

import org.testng.annotations.Test;

import io.restassured.RestAssured;

public class VerifyLogin {
@Test
public void verify() {
	
	HashMap<String,String> map=new HashMap<String,String>();
	map.put("email", "arish123@gmail.com");
	map.put("password", "Arish@123");
	RestAssured.given().formParams(map)
	
	.when().post(" https://automationexercise.com/api/verifyLogin")
	.then().log().all();
}
}
