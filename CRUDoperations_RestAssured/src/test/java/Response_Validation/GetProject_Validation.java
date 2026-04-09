package Response_Validation;

import static  org.hamcrest.Matchers.*;
import static org.testng.Assert.ARRAY_MISMATCH_TEMPLATE;

import org.testng.annotations.Test;

import io.restassured.RestAssured;

import static io.restassured.RestAssured.*;

public class GetProject_Validation {
@Test

public void getProject() {
	RestAssured.given().pathParam("projectId","NH_PROJ_205")
	
	// http method
	.when()
		.get("http://49.249.28.218:8091/project/{projectId}")
		
	//response
	.then().assertThat().statusCode(200)
				.statusLine(containsString("HTTP")).time(lessThan(5000l)).log().all();
	}
}

