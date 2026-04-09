package Parameters;

import java.io.File;

import org.testng.annotations.Test;

import io.restassured.RestAssured;

public class PostPet_ByForm {
	@Test
    public void PostPet_Form() {
		
    	File fn=new File("C:\\Users\\bharath\\Downloads\\arish.jpg");
		RestAssured.given().pathParam("petId",888888888).multiPart("file",fn)		
		
		.when().post("https://petstore.swagger.io/v2/pet/{petId}/uploadImage")
		
		.then().log().all();
    	
    }
}
