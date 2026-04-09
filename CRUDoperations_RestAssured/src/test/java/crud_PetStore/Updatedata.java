package crud_PetStore;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;

public class Updatedata {
	public static void main(String[] args) {
		
		// preCondition 
		RestAssured.given()
					.contentType(ContentType.JSON)
					.body("{\r\n"
							+ "    \"id\": 9223372036854775807,\r\n"
							+ "    \"category\": {\r\n"
							+ "        \"id\": 0,\r\n"
							+ "        \"name\": \"pet111\"\r\n"
							+ "    },\r\n"
							+ "    \"name\": \"cat\",\r\n"
							+ "    \"photoUrls\": [\r\n"
							+ "        \"string\"\r\n"
							+ "    ],\r\n"
							+ "    \"tags\": [\r\n"
							+ "        {\r\n"
							+ "            \"id\": 0,\r\n"
							+ "            \"name\": \"string\"\r\n"
							+ "        }\r\n"
							+ "    ],\r\n"
							+ "    \"status\": \"available\"\r\n"
							+ "}")
		
		// HTTP method
			.when()
				.put("https://petstore.swagger.io/v2/pet")
		
		//Response
			.then().statusCode(200).log().all();
		
	}
}
