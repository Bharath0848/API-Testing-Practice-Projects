package RequestChaining;

import org.testng.annotations.Test;

import POJO_Class.CreateProject;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

import static io.restassured.RestAssured.*;

import java.io.File;

public class ReqChaining_NinzaHRM {

	String p_id;
	@Test
	public void createProject() {
		
		File json=new File("./src/test/resources/CreateProject_Data.json");
		Response res=given().contentType(ContentType.JSON).body(json)
		
		.when().post("http://49.249.28.218:8091/addProject");
		
		p_id=res.jsonPath().getString("projectId");
		System.out.println("projectId----->"+p_id);
	}
	
	@Test(dependsOnMethods= {"createProject"})
	public void getProject() {
			RestAssured.given()
					
					// http method
					.when()
						.get("http://49.249.28.218:8091/project/"+p_id)
						
					//response
					.then().statusCode(200).log().all();
					}
	

 	@Test(dependsOnMethods= {"createProject","getProject"})
 	public void updateProj() {
 		
 		CreateProject obj=new CreateProject();
 		obj.setCreatedBy("snady08");
 		obj.setProjectName("PROJ08");
 		obj.setStatus("Ongoing");
 		obj.setTeamSize(0);
 		
 		given().contentType(ContentType.JSON).body(obj)
		
		// http method
		.when()
			.put("http://49.249.28.218:8091/project/"+p_id)
			
		//response
		.then().statusCode(200).log().all();
 		
 	}
 	
 	@Test(dependsOnMethods= {"createProject","getProject","updateProj"})
 	public void deleteProj() {
given()
		
		// http method
		.when()
			.delete("http://49.249.28.218:8091/project/"+p_id)
			
		//response
		.then().statusCode(204).log().all();
 		
 	}
}

