package stepDefination;

import io.cucumber.java.Before;

public class Hooks {

	@Before("@DeletePlace")
	public void BeforeScenario() {
		//execute this code only when place id is null
		//write a code that will give you place id
		
		StepDefination m = new StepDefination();
		if(StepDefination.place_id==null) {
			m.add_place_payload_with("Pritesh", "Marathi", "Ganesh Peth");
			m.user_calls_with_post_http_request("AddPlaceAPI", "POST");
			//m.v
		}
	}
	
}
