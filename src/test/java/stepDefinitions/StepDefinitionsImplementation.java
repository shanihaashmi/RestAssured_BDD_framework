package stepDefinitions;

import static io.restassured.RestAssured.given;
import static org.junit.Assert.*;
import java.io.IOException;
import io.cucumber.java.en.*;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;
import resources.APIResources;
import resources.TestDataBuild;
import resources.Utilities;

public class StepDefinitionsImplementation extends Utilities {

	RequestSpecification addPlaceReq;
	ResponseSpecification addPlaceRes;
	Response response;
	static String place_id;
	JsonPath js;
	TestDataBuild data = new TestDataBuild();
	APIResources endPoint;

	@Given("Add Place payload {string} {string} {string}")
	public void add_place_payload(String name, String address, String language) throws IOException {
		addPlaceReq = given().spec(requestSpecification()).body(data.addPlacePayload(name, address, language));
	}

	@When("User calls {string} with {string} http request")
	public void user_calls_with_post_http_request(String resource, String httpMethod) {
		addPlaceRes = new ResponseSpecBuilder().expectStatusCode(200).expectContentType(ContentType.JSON).build();
		endPoint = APIResources.valueOf(resource);
		if (httpMethod.equalsIgnoreCase("get")) {
			response = addPlaceReq.when().get(endPoint.getResource()).then().spec(addPlaceRes).extract().response();
		} else if (httpMethod.equalsIgnoreCase("post")) {
			response = addPlaceReq.when().post(endPoint.getResource()).then().spec(addPlaceRes).extract().response();
		}

	}

	@Then("Api call got success with status code {int}")
	public void api_call_got_success_with_status_code(Integer int1) {
		assertEquals(response.getStatusCode(), 200);
	}

	@And("{string} in response body is {string}")
	public void in_response_body_is(String keyValue, String ExpectedValue) {
		assertEquals(getResponse(response, keyValue), ExpectedValue);
	}

	@And("verify place_id created maps to {string} using {string}")
	public void verify_place_id_craeted_maps_to_using(String expectedName, String resource) throws IOException {
		place_id = getResponse(response, "place_id");
		addPlaceReq = given().spec(requestSpecification()).queryParam("place_id", getResponse(response, "place_id"));
		user_calls_with_post_http_request(resource, "GET");
		assertEquals(getResponse(response, "name"), expectedName);
	}

	@Given("Add Delete Payload")
	public void add_delete_payload() throws IOException {
		addPlaceReq = given().spec(requestSpecification()).body(data.deletePlacePayload(place_id));
	}

}
