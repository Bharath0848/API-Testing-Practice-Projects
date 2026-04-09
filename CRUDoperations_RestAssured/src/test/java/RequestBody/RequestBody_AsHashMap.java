package RequestBody;

import java.util.HashMap;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;

public class RequestBody_AsHashMap {
public static void main(String[] args) {
	
	HashMap<Object,Object> data=new HashMap<Object,Object>();
	data.put("createdBy","Sandy");
	data.put("projectName","Proj_77");
	data.put("status","Created");
	data.put("teamSize",0);
	
	
	// precondition
	RestAssured.given().contentType(ContentType.JSON).body(data)
	
	//HttpMethod
	.when().post("http://49.249.28.218:8091/addProject")
	
	//Response 
	.then().log().all();
}
}
