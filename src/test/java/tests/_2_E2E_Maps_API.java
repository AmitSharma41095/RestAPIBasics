package tests;

import static io.restassured.RestAssured.given;

import org.testng.Assert;

import files.Payload;
import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;

public class _2_E2E_Maps_API {

	public static void main(String[] args) {


		//Add place
		System.out.println("********** Add Place **********************");
		RestAssured.baseURI="https://rahulshettyacademy.com";
		String response = given().log().all().queryParam("key", "qaclick123")
				.header("Content-Type","application/json")
				.body(Payload.AddPlace())
		.when().post("maps/api/place/add/json")
		.then().assertThat().statusCode(200).extract().response().asString();
		
		System.out.println("POST Response body : "+response);
		
		JsonPath js = new JsonPath(response);
		String place_id = js.getString("place_id");
		System.out.println("Place id : "+place_id);
		
		//update place
		System.out.println("********** Update Place **********************");
		String updatedAddress = "New Delhi";
		String updateResponse = given().log().all().queryParam("key", "qaclick123").header("Content-Type","application/json")
		.body("{\r\n"
				+ "\"place_id\":\""+place_id+"\",\r\n"
				+ "\"address\":\""+updatedAddress+"\",\r\n"
				+ "\"key\":\"qaclick123\"\r\n"
				+ "}")
		.when().put("maps/api/place/update/json")
		.then().assertThat().statusCode(200).extract().response().asString();
		
		System.out.println("PUT Response body : "+updateResponse);
		JsonPath js1 = new JsonPath(updateResponse);
		String message = js1.getString("msg");
		System.out.println("Update response message :"+message);
		Assert.assertEquals(message, "Address successfully updated");
		
		//get place
		System.out.println("********** Get Place **********************");
		String getResponse = given().log().all().queryParam("key", "qaclick123")
				.queryParam("place_id", place_id)
		.when().get("maps/api/place/get/json")
		.then().assertThat().statusCode(200).extract().response().asString();
		
		System.out.println("GET Response body : "+getResponse);
		JsonPath js2 = new JsonPath(getResponse);
		String address = js2.getString("address");
		System.out.println("Get address :"+address);
		Assert.assertEquals(address, updatedAddress);
		
		//delete place
		System.out.println("********** Delete Place **********************");
		String deleteResponse = given().log().all().queryParams("key","qaclick123").header("Content-Type","application/json")
			.body("{\r\n"
					+ "    \"place_id\":\""+place_id+"\"\r\n"
					+ "}")
		.when().delete("maps/api/place/delete/json")
		.then().assertThat().statusCode(200).extract().response().asString();
		
		System.out.println("DELETE Response body : "+deleteResponse);
		JsonPath js3 = new JsonPath(deleteResponse);
		String status = js3.getString("status");
		System.out.println("Delete Status :"+status);
		Assert.assertEquals(status, "OK");
		

	}

}
