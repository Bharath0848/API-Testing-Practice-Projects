package Response_Validation;

import static  org.hamcrest.Matchers.*;

import org.hamcrest.Matcher;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;

import static io.restassured.RestAssured.*;


public class AddProject_Validation {
@Test
public void addProject() {
	RestAssured.given().contentType(ContentType.JSON).body("{\r\n"
			+ "  \"createdBy\": \"sandy11\",\r\n"
			+ "  \"projectName\": \"PROJ_11\",\r\n"
			+ "  \"status\": \"Created\",\r\n"
			+ "  \"teamSize\": 0\r\n"
			+ "}")
	
	// http method
	.when()
		.post("http://49.249.28.218:8091/addProject")
		
	//response
	.then().log().all().assertThat().statusCode(201)
	.statusLine(containsString("HTTP")).time(lessThan(5000l)).body("createdBy",is("sandy11")).body("status",is("Created"))
			.body("projectName",is("PROJ_11")).statusCode(201).statusLine(containsString("HTTP")).time(lessThan(5000l));
	
	}
}
