package pageOperation;


import com.aventstack.extentreports.gherkin.model.Given;

import  io.restassured.RestAssured;

public class ApiLogic {
	
	
	
	public static void autho(String username, String password, String url, int statusCode) {
		RestAssured.given()
		.auth().basic(username,password).
		get(url).then()
		.statusCode(statusCode);
		
	RestAssured.given().header("","");
	
		
	}
	

}
