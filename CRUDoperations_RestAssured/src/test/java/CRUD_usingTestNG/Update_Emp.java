package CRUD_usingTestNG;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;

public class Update_Emp {
	@Test
    public void update_pet() {

        RestAssured.given()
        .contentType(ContentType.JSON)
        .body("{\r\n"
                + "    \"id\": 1,\r\n"
                + "    \"category\": {\"id\": 0,\"name\": \"pet111\"},\r\n"
                + "    \"name\": \"cat\",\r\n"
                + "    \"photoUrls\": [\"string\"],\r\n"
                + "    \"tags\": [{\"id\": 0,\"name\": \"string\"}],\r\n"
                + "    \"status\": \"available\"\r\n"
                + "}")

        .when()
        .put("https://petstore.swagger.io/v2/pet")

        .then()
        .statusCode(200)
        .log().all();
    }
}
