package stepDefinitions;

import java.io.IOException;

import io.cucumber.java.Before;

public class Hooks {

	@Before("@DeletePlace")
	public void beforeScenario() throws IOException {
		StepDefinitionsImplementation s = new StepDefinitionsImplementation();
		if (StepDefinitionsImplementation.place_id == null) {
			s.add_place_payload("Test", "Chennai", "English");
			s.user_calls_with_post_http_request("addPlaceAPI", "Post");
			s.verify_place_id_craeted_maps_to_using("Test", "getPlaceAPI");
		}
	}

}
