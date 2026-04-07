package tests;

import static io.restassured.RestAssured.given;

import java.util.ArrayList;

import files.Payload;
import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import pojoClasses.AddPlace;
import pojoClasses.AddPlace_Location;

public class _10_Serialization_test {

	public static void main(String[] args) {

		//Create the payload using java object
		AddPlace ap = new AddPlace();
		ap.setAccuracy(50);
		ap.setName("Amit New house");
		ap.setPhone_number("(+91) 983 893 3937");
		ap.setAddress("Uttam Nagar");
		ap.setWebsite("http://google.com");
		ap.setLanguage("English");
		
		ArrayList<String> setTypeList = new ArrayList<String>();
		setTypeList.add("Shoe");
		setTypeList.add("Park");
		ap.setTypes(setTypeList);
		
		AddPlace_Location apl = new AddPlace_Location();
		apl.setLat(-38.383494);
		apl.setLng(33.427362);
		ap.setLocation(apl);
		
		
		//serialization - body contains java object
		System.out.println("********** Add Place **********************");
		RestAssured.baseURI="https://rahulshettyacademy.com";
		String response = given().log().all().queryParam("key", "qaclick123")
				.header("Content-Type","application/json")
				.body(ap)
		.when().post("maps/api/place/add/json")
		.then().assertThat().statusCode(200).extract().response().asString();
		
		System.out.println("POST Response body : "+response);
		
		JsonPath js = new JsonPath(response);
		String place_id = js.getString("place_id");
		System.out.println("Place id : "+place_id);

	}

}
