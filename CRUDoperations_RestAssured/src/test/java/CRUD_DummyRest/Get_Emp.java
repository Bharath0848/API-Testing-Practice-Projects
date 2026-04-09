package CRUD_DummyRest;

import io.restassured.RestAssured;


public class Get_Emp {
	public static void main(String[] args) {
		//precondition
		RestAssured.given()
		
		//HttpMethod
		.when()
			.get("https://dummy.restapiexample.com/api/v1/employee/1")
			
		//response
		.then().statusCode(200)
			.log().all();
	}
}
