package CRUD_DummyRest;

import io.restassured.RestAssured;


public class Delete_Emp {
	public static void main(String[] args) {
		//precondition
		RestAssured.given()
		
		//HttpMethod
		.when()
			.delete("https://dummy.restapiexample.com/api/v1/delete/9038")
			
		//response
		.then().statusCode(200)
			.log().all();
	}
}
