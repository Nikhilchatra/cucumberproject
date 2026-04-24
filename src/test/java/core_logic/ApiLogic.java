package core_logic;

import java.text.ParseException;
import java.util.ArrayList;
import java.util.Date;

import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class ApiLogic {
	
	
	public static boolean isAPiReportNeeded;
	public static String apiReportFilePath;
	public static ArrayList<String> data;
	
	private static String accessToken;
	private static long tokenExpirationTime;
	
	
	public static String getTokenUser() throws org.json.simple.parser.ParseException, ParseException {
		// Check if the token is already generated and valid
		if (accessToken != null && new Date().getTime() < tokenExpirationTime) {
			return accessToken;
		}

		// Generate a new token
		RequestSpecification httpRequest = RestAssured.given();
		httpRequest.header("Content-Type", "application/x-www-form-urlencoded");
		httpRequest.formParam("grant_type", "password");
		httpRequest.formParam("client_id", "ce-service");
		httpRequest.formParam("client_secret", "Yd7QdVPT961Jfxi43Nze7dOurFHZSFJY");
		httpRequest.formParam("Scope", "profile");
		httpRequest.formParam("username", "c-VikramN");
		httpRequest.formParam("password", "Itachi@301996");

		Response response = httpRequest.post("https://ue1-lower-apps-keycloak.crisil.local/realms/Combined_Product_Portal-QA/protocol/openid-connect/token");

		JSONObject jObj = (JSONObject) new JSONParser().parse(response.body().asString());
		accessToken = (String) jObj.get("access_token");
		long expiresIn = Long.parseLong(jObj.get("expires_in").toString()); // Token expiration time in seconds
		tokenExpirationTime = new Date().getTime() + (expiresIn * 1000); // Convert to milliseconds

		System.out.println("Access Token: " + accessToken);
		return accessToken;
	}

}
