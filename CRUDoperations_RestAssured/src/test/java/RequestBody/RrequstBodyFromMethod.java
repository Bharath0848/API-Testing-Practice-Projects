package RequestBody;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;

public class RrequstBodyFromMethod {
public static void main(String[] args) {
	//precondition
	RestAssured.given().contentType(ContentType.JSON)
			.body(Payload.createProject())
	//Http method
	.when().post("http://49.249.28.218:8091/addProject")
	
	//response
	.then().statusCode(201).log().all();
}
}
