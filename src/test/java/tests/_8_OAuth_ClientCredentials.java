package tests;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;

import static io.restassured.RestAssured.*;

import java.util.HashMap;

public class _8_OAuth_ClientCredentials {

	public static void main(String[] args) {

		RestAssured.baseURI="https://rahulshettyacademy.com/";
		
		HashMap<String, String> inputFormParams = new HashMap<String, String>();
		inputFormParams.put("client_id", "692183103107-p0m7ent2hk7suguv4vq22hjcfhcr43pj.apps.googleusercontent.com");
		inputFormParams.put("client_secret", "erZOWM9g3UtwNRj340YYaK_W");
		inputFormParams.put("grant_type", "client_credentials");
		inputFormParams.put("scope", "trust");
		
		//get the access token
		String response = given().formParams(inputFormParams).log().all()
		.when().post("https://rahulshettyacademy.com/oauthapi/oauth2/resourceOwner/token")
		.then().assertThat().statusCode(200).extract().response().asString();
		
		JsonPath js = new JsonPath(response);
		String access_token = js.getString("access_token");
		System.out.println("access_token :::::"+access_token);
		
		//pass the access token to the getcourse details
		String getCourseResponse = given().urlEncodingEnabled(false).queryParam("access_token", access_token).log().all()
		.when().get("https://rahulshettyacademy.com/oauthapi/getCourseDetails")
		.then().assertThat().extract().response().asString();
		
		System.out.println("Response of getCourse :: "+getCourseResponse);

	}

}
