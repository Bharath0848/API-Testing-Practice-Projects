package CRUD_usingTestNG;

import org.testng.annotations.Test;

import io.restassured.RestAssured;

public class Delete_Emp {
	@Test
    public void delete_pet() {

        RestAssured.given()

        .when()
        .delete("https://petstore.swagger.io/v2/pet/1")

        .then()
        .statusCode(200)
        .log().all();
    }
}
