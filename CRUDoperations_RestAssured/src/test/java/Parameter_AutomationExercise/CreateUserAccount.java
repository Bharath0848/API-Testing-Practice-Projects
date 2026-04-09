package Parameter_AutomationExercise;

import java.util.HashMap;

import org.testng.annotations.Test;

import io.restassured.RestAssured;

public class CreateUserAccount {
  @Test
  public void createUser() {
	  

		HashMap<String, Object> data = new HashMap<>();
		
		data.put("name", "Arish");
		data.put("email", "arish123@gmail.com");
		data.put("password", "Arish@123");
		
		data.put("title", "Mr");
		data.put("birth_date", "10");
		data.put("birth_month", "August");
		data.put("birth_year", "2000");
		
		data.put("firstname", "Arish");
		data.put("lastname", "Khan");
		
		data.put("company", "Tech Solutions");
		
		data.put("address1", "45 Lake View Street");
		data.put("address2", "Near Central Park");
		
		data.put("country", "India");
		data.put("zipcode", "600028");
		
		data.put("state", "Tamil Nadu");
		data.put("city", "Chennai");

data.put("mobile_number", "9876543210");
	  RestAssured.given().formParams(data)
	  .when().post("https://automationexercise.com/api/createAccount")
	  .then().log().all();
	  
  }
  
}
