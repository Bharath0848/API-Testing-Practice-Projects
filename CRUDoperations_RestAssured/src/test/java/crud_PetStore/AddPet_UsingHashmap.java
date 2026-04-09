package crud_PetStore;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.lessThan;

public class AddPet_UsingHashmap {
	@Test
	public void add_pet() {
		HashMap<String, Object> category = new HashMap<>();
        category.put("id",848);
        category.put("name", "CAT_48");
        HashMap<String, Object> tag = new HashMap<>();
        tag.put("id", 848);
        tag.put("name", "ABC");
        List<HashMap<String, Object>> tagsList = new ArrayList<>();
        tagsList.add(tag);
        List<String> photoUrls = new ArrayList<>();
        photoUrls.add("ph_url");
        
        HashMap<String, Object> body = new HashMap<>();
        body.put("id", 848);
        body.put("category", category);
        body.put("name", "doggie");
        body.put("photoUrls", photoUrls);
        body.put("tags", tagsList);
        body.put("status", "available");

        given()
        .contentType(ContentType.JSON).body(body)
        				.when().post("https://petstore.swagger.io/v2/pet")
        .then().log().all().assertThat().statusCode(201)
    	.statusLine(containsString("HTTP")).time(lessThan(5000l));
	}
	
	@Test(dependsOnMethods = {"add_pet"})
	public void getPet() {
		  given()
	      	.when().get("https://petstore.swagger.io/v2/pet/1")
	        .then().log().all();
	}
	
//	@Test(dependsOnMethods = {"getPet"})
//	public void updatePet() {
//		
//	}
	
	@Test(dependsOnMethods = {"getPet"})
	public void deletePet() {
		given()
		
		//Http method
		.when()
			.delete("https://petstore.swagger.io/v2/pet/9223372036854775807")
			
		// response
		.then()
			.statusCode(200).log().all();
	}
	
	
	
	
	
}
