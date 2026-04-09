package CRUD_NinzaHRM;

import io.restassured.RestAssured;

public class Delete_Project {
public static void main(String[] args) {
	//preconditioon
	RestAssured.given()
	
	//Http Method
	.when()
		.delete("http://49.249.28.218:8091/project/NH_PROJ_2906")
	
	//response
	.then().statusCode(204)
		.log()
			.all();	
}
}
