package CRUD_NinzaHRM;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;

public class Update_Project {
	public static void main(String[] args) {
		//precondition
		RestAssured.given().contentType(ContentType.JSON).body("{\r\n"
				+ "  \"createdBy\": \"Sandy\",\r\n"
				+ "  \"projectName\": \"PROJ_0848\",\r\n"
				+ "  \"status\": \"Ongoing\",\r\n"
				+ "  \"teamSize\": 0\r\n"
				+ "}")
		
		// http method
		.when()
			.put("http://49.249.28.218:8091/project/NH_PROJ_2906")
			
		//response
		.then().statusCode(200).log().all();
		}
}
