package Assignment_GitHub;

import java.io.File;

import static org.hamcrest.Matchers.*;
import org.testng.annotations.Test;

import io.restassured.http.ContentType;

import static io.restassured.RestAssured.*;

public class CRUD_OP_GIT {
	String token="\"YOUR_TOKEN_HERE\"";
	
   @Test
   public void create_repo() {
	 File json=new File("./src/test/resources/CreateRepo.json");
	 
	 given().contentType(ContentType.JSON).body(json).header("Authorization","Bearer "+ token)
	 
	 .when().post("https://api.github.com/user/repos")
	 
	 .then().log().all().assertThat().body("name",equalTo("AssignR1")).statusCode(201).statusLine(containsString("HTTP")).time(lessThan(5000l));
   }
   
   @Test(dependsOnMethods = {"create_repo"})
   public void getRepo() {
	   given().header("Authorization","Bearer "+ token)
	   .when().get(" https://api.github.com/repos/Bharath0848/AssignR1")
	   .then().log().all().assertThat().statusCode(200).statusLine(containsString("HTTP")).time(lessThan(5000l));
   }
   
   @Test(dependsOnMethods = {"getRepo"})
   public void updRepo() {
	     
		 
		 given().contentType(ContentType.JSON).body("{\r\n"
		 		+ "	\"name\":\"AssignR1\",\r\n"
		 		+ "	\"description\":\"This!\",\r\n"
		 		+ "	\"homepage\":\"https://github.com\",\r\n"
		 		+ "	\"private\":false,\r\n"
		 		+ "	\"is_template\":true	\r\n"
		 		+ "}").header("Authorization","Bearer "+ token)
		 
		 .when().patch(" https://api.github.com/repos/Bharath0848/AssignR1")
		 
		 .then().log().all().assertThat().body("name",equalTo("AssignR1")).statusCode(200).statusLine(containsString("HTTP")).time(lessThan(5000l));
	   
   }
   
   @Test(dependsOnMethods = {"updRepo"})
   public void delete() {
	   given().header("Authorization","Bearer "+ token)
	   .when().delete(" https://api.github.com/repos/Bharath0848/AssignR1")
	   .then().log().all().assertThat().statusCode(204).statusLine(containsString("HTTP")).time(lessThan(5000l));
   }
   

   
}
