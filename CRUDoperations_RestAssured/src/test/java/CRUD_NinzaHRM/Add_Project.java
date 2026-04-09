package CRUD_NinzaHRM;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;

public class Add_Project {
public static void main(String[] args) {
	//precondition
	RestAssured.given().contentType(ContentType.JSON).body("{\r\n"
			+ "  \"createdBy\": \"Sandy08\",\r\n"
			+ "  \"projectName\": \"PROJ_0848\",\r\n"
			+ "  \"status\": \"Created\",\r\n"
			+ "  \"teamSize\": 0\r\n"
			+ "}")
	
	// http method
	.when()
		.post("http://49.249.28.218:8091/addProject")
		
	//response
	.then().statusCode(201).log().all();
	}
}
