package CRUD_FakeRestApi;

import io.restassured.RestAssured;

public class Delete_Activity {
	public static void main(String[] args) {
		//precondition
		RestAssured.given()
		
		//HttpMethod
		.when()
			.get("https://fakerestapi.azurewebsites.net/api/v1/Activities/8")
			
		//response
		.then().statusCode(200)
			.log().all();
	}
}
