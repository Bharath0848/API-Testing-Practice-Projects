package Response_Validation;

import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.is;
import static org.hamcrest.Matchers.lessThan;

import java.util.HashMap;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;

public class UpdateProject_Validation {

    @Test
    public void updateProject() {

        HashMap<String,Object> map = new HashMap<>();
        map.put("createdBy", "sandy11");
        map.put("projectName", "PROJ_11");
        map.put("status", "Ongoing");
        map.put("teamSize", 0);

        RestAssured.given()
            .contentType(ContentType.JSON)
            .body(map)
            .pathParam("projectId", "NH_PROJ_187")

        .when()
            .put("http://49.249.28.218:8091/project/{projectId}")

        .then()
            .log().all()
            .assertThat().statusCode(200)
            .statusLine(containsString("HTTP"))
            .time(lessThan(5000L))
            .body("createdBy", is("sandy11"))
            .body("status", is("Ongoing"))
            .body("projectName", is("PROJ_11"));
    }
}