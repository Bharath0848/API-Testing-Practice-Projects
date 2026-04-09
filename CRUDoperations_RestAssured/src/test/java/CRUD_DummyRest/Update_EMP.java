package CRUD_DummyRest;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;

public class Update_EMP {
	public static void main(String[] args) {
		//precondition
		RestAssured.given().contentType(ContentType.JSON).body("{\r\n"
				+ "  \"name\": EMP_08,\r\n"
				+ "  \"salary\": \"10000000\",\r\n"
				+ "  \"age\": \"29\",\r\n"
				+ "}")
		
		//HttpMethod
		.when()
			.put("https://dummy.restapiexample.com/api/v1/update/9038")
			
		//response
		.then().statusCode(200)
			.log().all();
	}
}
