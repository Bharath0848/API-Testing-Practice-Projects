package CRUD_DummyRest;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;

public class Create_Emp {
	
		public static void main(String[] args) {
			//precondition
			RestAssured.given().contentType(ContentType.JSON).body("{\r\n"
					+ "  \"name\": EMP_0848,\r\n"
					+ "  \"salary\": \"10000000\",\r\n"
					+ "  \"age\": \"29\",\r\n"
					+ "}")
			
			//HttpMethod
			.when()
				.post("https://dummy.restapiexample.com/api/v1/create")
				
			//response
			.then().statusCode(200)
				.log().all();
		}
	}


