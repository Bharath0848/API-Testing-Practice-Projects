package CRUD_FakeRestApi;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;

public class Update_Activities {
	public static void main(String[] args) {
		//precondition
		RestAssured.given().contentType(ContentType.JSON).body("{\r\n"
				+ "  \"id\": 848,\r\n"
				+ "  \"title\": \"Act_848\",\r\n"
				+ "  \"dueDate\": \"2026-03-07T05:55:13.250Z\",\r\n"
				+ "  \"completed\": false\r\n"
				+ "}")
		
		//HttpMethod
		.when()
			.put("https://fakerestapi.azurewebsites.net/api/v1/Activities/848")
			
		//response
		.then().statusCode(200)
			.log().all();
	}
}
