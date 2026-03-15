package StepDefination;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class ApiStepDefinitions {
    private Response response;

    @Given("API endpoint is {string}")
    public void api_endpoint_is(String endpoint) {
        RestAssured.baseURI = endpoint;
    }

    @When("User sends GET request to {string}")
    public void user_sends_get_request_to(String path) {
        response = given()
                .when()
                .get(path);
    }

    @Then("Response status should be {int}")
    public void response_status_should_be(int statusCode) {
        response.then().statusCode(statusCode);
    }

    @Then("Response should contain {string}")
    public void response_should_contain(String key) {
        response.then().body("$", hasKey(key));
    }
}
