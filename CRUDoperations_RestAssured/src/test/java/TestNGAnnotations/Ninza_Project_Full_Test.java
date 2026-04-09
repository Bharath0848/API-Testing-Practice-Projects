package TestNGAnnotations;

import org.testng.Assert;
import org.testng.annotations.Test;
import io.restassured.response.Response;
import java.util.HashMap;
import static io.restassured.RestAssured.*;

public class Ninza_Project_Full_Test {

    String projid;

    @Test
    public void addProjectTest() {

        baseURI = "http://49.249.28.218:8091";

        HashMap<String, Object> map = new HashMap<>();
        map.put("createdBy", "Sandy");
        map.put("projectName", "N1");
        map.put("status", "Created");
        map.put("teamSize", 0);

        Response res = given()
                .contentType("application/json")
                .body(map)
                .when()
                .post("/addProject");

        res.then().log().all();

        Assert.assertEquals(res.getStatusCode(), 201);

        projid = res.jsonPath().getString("projectId");

        Assert.assertEquals(res.jsonPath().getString("status"), "Created");
        Assert.assertTrue(res.getHeader("Content-Type").contains("application/json"));
        Assert.assertTrue(res.getTime() < 3000);
    }

    @Test(dependsOnMethods = "addProjectTest")
    public void getProjectTest() {

        Response res = given()
                .pathParam("projectId", projid)
                .when()
                .get("/project/{projectId}");

        res.then().log().all();

        Assert.assertEquals(res.getStatusCode(), 200);
        Assert.assertEquals(res.jsonPath().getString("projectId"), projid);
        Assert.assertTrue(res.getHeader("Content-Type").contains("application/json"));
    }

    @Test(dependsOnMethods = "getProjectTest")
    public void updateProjectTest() {

        String updatedName = "Ninza_Updated_" + System.currentTimeMillis();

        HashMap<String, Object> map = new HashMap<>();
        map.put("createdBy", "Sandy_Updated");
        map.put("projectName", updatedName);
        map.put("status", "Completed");
        map.put("teamSize", 0);

        Response res = given()
                .contentType("application/json")
                .pathParam("projectId", projid)
                .body(map)
                .when()
                .put("/project/{projectId}");

        res.then().log().all();

        Assert.assertEquals(res.getStatusCode(), 200);
        Assert.assertEquals(res.jsonPath().getString("status"), "Completed");
        Assert.assertEquals(res.jsonPath().getString("createdBy"), "Sandy_Updated");
        Assert.assertEquals(res.jsonPath().getInt("teamSize"), 0);
        Assert.assertTrue(res.getHeader("Content-Type").contains("application/json"));
        Assert.assertTrue(res.getTime() < 3000);
    }
    @Test(dependsOnMethods = "updateProjectTest")
    public void deleteProjectTest() {

        Response res = given()
                .pathParam("projectId", projid)
                .when()
                .delete("/project/{projectId}");

        Assert.assertEquals(res.getStatusCode(), 204);
    }
}