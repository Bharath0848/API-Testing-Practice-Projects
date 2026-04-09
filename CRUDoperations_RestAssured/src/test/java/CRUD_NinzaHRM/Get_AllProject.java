package CRUD_NinzaHRM;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;

public class Get_AllProject {
	public static void main(String[] args) {
		//precondition
		RestAssured.given()
		
		// http method
		.when()
			.get("http://49.249.28.218:8091/projects")
			
		//response
		.then().statusCode(200).log().all();
		}
}
