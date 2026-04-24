package api_stepdefs;

import org.testng.Assert;

import api.SampleAPI;
import io.cucumber.cienvironment.internal.com.eclipsesource.json.ParseException;
import io.cucumber.java.en.Then;

public class SampleAPIStepDef {
	
	SampleAPI sampleAPI;
	
	public SampleAPIStepDef() {
		sampleAPI = new SampleAPI();
	}
	
	
	
	
	
	
	@Then("Verify the receive Method Not Allowed response from the executeRepoScript API")
	public void verify_the_receive_method_not_allowed_response_from_the_execute_repo_script_api() throws ParseException, java.text.ParseException, org.json.simple.parser.ParseException {
		 Assert.assertTrue(sampleAPI.getResponseFromApiAfterChangingMethodType(),"Failed:To Get 200 response from API"); 

	}

}
