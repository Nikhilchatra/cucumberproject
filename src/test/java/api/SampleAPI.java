package api;

import java.text.ParseException;

import core_logic.ApiLogic;
import core_logic.CommonLogics;
import data_Providers.ConfigReader;
import data_Providers.SampleConstants;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class SampleAPI {
	
	ConfigReader configReader;
	
	public SampleAPI() {
		configReader = new ConfigReader();
	}
	
	
	public boolean getResponseFromApiAfterChangingMethodType() throws ParseException, java.text.ParseException, org.json.simple.parser.ParseException {
		String URL = configReader.getBaseUrl()+ configReader.getAdoIntegrationApiEndPoint();
		System.out.println("URL: " + URL);
		RequestSpecification httpRequest = CommonLogics.instantiateRestAssured();
		httpRequest.header("Content-Type", "application/json");
		httpRequest.header("Authorization", "Bearer" + ApiLogic.getTokenUser());
		
		
		httpRequest.body(SampleConstants.GET_ADOINTEGRATION_API_WITH_VALID_DATA);
		Response response = httpRequest.get(URL);
		System.out.println("response: " + response.getBody().toString());
		
		int statuscode=response.getStatusCode();
		System.out.println("HTTP STATUS CODEEEEE:"+statuscode);

		return CommonLogics.validateJsonResponseEntries(response,SampleConstants.GET_RESPONSE_FROM_API);
	}

}
