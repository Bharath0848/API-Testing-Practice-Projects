package CRUD_NinzaHRM;

import io.restassured.RestAssured;

public class getSingleProject {
	public static void main(String[] args) {
		//precondition
		RestAssured.given()
		
		// http method
		.when()
			.get("http://49.249.28.218:8091/project/NH_PROJ_0848")
			
		//response
		.then().statusCode(200).log().all();
		}
}
