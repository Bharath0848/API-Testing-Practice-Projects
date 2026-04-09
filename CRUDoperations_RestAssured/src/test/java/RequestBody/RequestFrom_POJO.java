package RequestBody;

import org.testng.annotations.Test;

import POJO_Class.CreateProject;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;

public class RequestFrom_POJO {
   @Test
   public void create() {
	   
	   CreateProject obj=new CreateProject();
	   obj.setCreatedBy("Arish");
	   obj.setProjectName("ArishDivya");
	   obj.setStatus("Created");
	   obj.setTeamSize(0);
	   
	   RestAssured.given().contentType(ContentType.JSON).body(obj)
	   
	   .when().post("http://49.249.28.218:8091/addProject")
		
		//response
		.then().statusCode(201).log().all();
   }
   
}
