package crud_PetStore;

import java.util.Arrays;

import org.testng.annotations.Test;

import POJO_Class.Category;
import POJO_Class.Pet;
import POJO_Class.Tag;
import io.restassured.http.ContentType;

import static io.restassured.RestAssured.*;

public class AddPet_POJO {
	@Test
	public void addPet() {

		Category category = new Category(1,"Dog");

		Tag tag = new Tag(1,"Pet");

		Pet pet = new Pet();
		pet.setId(101);
		pet.setCategory(category);
		pet.setName("doggie");
		pet.setPhotoUrls(Arrays.asList("url1"));
		pet.setTags(Arrays.asList(tag));
		pet.setStatus("available");

		given()
		.contentType(ContentType.JSON)
		.body(pet)
		.when()
		.post("https://petstore.swagger.io/v2/pet")
		.then()
		.log().all();
	}
	@Test(dependsOnMethods = {"addPet"})
	public void getPet() {
		  given()
	      	.when().get("https://petstore.swagger.io/v2/pet/9223372036854775807")
	        .then().log().all();
	}
	
	@Test(dependsOnMethods = {"getPet"})
	public void delete() {
		given()
		.when()
		.delete("https://petstore.swagger.io/v2/pet/101")
		.then()
		.log().all();
	}
	

}
