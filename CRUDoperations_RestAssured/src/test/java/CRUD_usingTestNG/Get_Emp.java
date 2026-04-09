package CRUD_usingTestNG;

import org.testng.annotations.Test;

import io.restassured.RestAssured;

public class Get_Emp {
	@Test
    public void get_Pet() {

        RestAssured.given()

        .when()
        .get("https://petstore.swagger.io/v2/pet/1")

        .then()
        .statusCode(200)
        .log().all();
    }
}
