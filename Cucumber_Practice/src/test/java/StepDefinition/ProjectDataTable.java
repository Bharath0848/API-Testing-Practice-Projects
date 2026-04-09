package StepDefinition;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import POJO_Class.Project_POJO;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.*;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class ProjectDataTable {

    List<Map<String, String>> data;
    List<Response> responses = new ArrayList<>();
    
    @Given("Set the uri")
    public void set() {
    	RestAssured.baseURI="http://49.249.28.218:8091";
    }
    
    @Given("user has project details")
    public void userdetails(DataTable dataTable) {

        data = dataTable.asMaps(String.class, String.class);
    }

    @When("user sends POST request to {string}")
    public void user_sends_post_request(String endpoint) {

        for (Map<String, String> row : data) {

            String createdBy = row.get("createdBy");
            String name = row.get("name");
            String status = row.get("status");
            int teamSize = Integer.parseInt(row.get("teamSize"));

            Project_POJO proj = new Project_POJO();
            proj.setCreatedBy(createdBy);
            proj.setProjectName(name);
            proj.setStatus(status);
            proj.setTeamSize(teamSize);

            Response res = RestAssured
                    .given()
                    .contentType(ContentType.JSON)
                    .body(proj)
                    .when()
                    .post(endpoint);

            responses.add(res); 

            System.out.println("Created Project: " + name);
        }
    }

    @Then("status code should be {int}")
    public void status_code_should_be(Integer statusCode) {

        for (Response r : responses) {
            r.then().assertThat().statusCode(statusCode);
        }
    }
}