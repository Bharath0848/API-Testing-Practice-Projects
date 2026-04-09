package crud_PetStore;

import io.restassured.RestAssured;

public class GetDetailsofPet {

	public static void main(String[] args) {
		
		// GET 
		
		
		//find the pet by using the id
//		RestAssured.given()
//		
//		.when()
//			.get("https://petstore.swagger.io/v2/pet/1")
//			.then().statusCode(200).log().all();
	
		
		// find the pet by status
//		RestAssured.when().get("https://petstore.swagger.io/v2/pet/findByStatus?status=unavailable")
//		.then().statusCode(200).log().all();
//		
		// get all products 
//		RestAssured.when().get("https://petstore.swagger.io/v2/store/inventory")
//		.then().statusCode(200).log().all();
		
		// get products from shopperStack
		RestAssured.when().get("https://www.shoppersstack.com/shopping/products")
		.then().statusCode(200).log().all(); //error needs authorization
		
		
		
		
		
		//Add a pet 
//		RestAssured.given().body()
	}
}
