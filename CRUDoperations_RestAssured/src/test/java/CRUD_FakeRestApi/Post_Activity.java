package CRUD_FakeRestApi;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;

public class Post_Activity {
	public static void main(String[] args) {
		//precondition
		RestAssured.given().contentType(ContentType.JSON).body("{\r\n"
				+ "  \"id\": 848,\r\n"
				+ "  \"title\": \"Acting\",\r\n"
				+ "  \"dueDate\": \"2026-03-07T05:55:13.250Z\",\r\n"
				+ "  \"completed\": true\r\n"
				+ "}")
		
		//HttpMethod
		.when()
			.post("https://fakerestapi.azurewebsites.net/api/v1/Activities")
			
		//response
		.then().statusCode(200)
			.log().all();
	}
}
