package CRUD_usingTestNG;

import org.testng.annotations.Test;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;

public class TestNG_CRUD {

    @Test(priority = 1)
    public void create_Emp() {

        RestAssured.given()
        .contentType(ContentType.JSON)
        .body("{\r\n"
                + "  \"id\": 1,\r\n"
                + "  \"category\": {\r\n"
                + "    \"id\": 0,\r\n"
                + "    \"name\": \"pet112\"\r\n"
                + "  },\r\n"
                + "  \"name\": \"doggie\",\r\n"
                + "  \"photoUrls\": [\"string\"],\r\n"
                + "  \"tags\": [{\"id\": 0,\"name\": \"string\"}],\r\n"
                + "  \"status\": \"available\"\r\n"
                + "}")

        .when()
        .post("https://petstore.swagger.io/v2/pet")

        .then()
        .statusCode(200)
        .log().all();
    }

    @Test(priority = 2)
    public void get_Pet() {

        RestAssured.given()

        .when()
        .get("https://petstore.swagger.io/v2/pet/1")

        .then()
        .statusCode(200)
        .log().all();
    }

    @Test(priority = 3)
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

    @Test(priority = 4)
    public void delete_pet() {

        RestAssured.given()

        .when()
        .delete("https://petstore.swagger.io/v2/pet/1")

        .then()
        .statusCode(200)
        .log().all();
    }
}