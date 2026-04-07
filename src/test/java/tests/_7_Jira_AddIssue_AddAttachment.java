package tests;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;

import static io.restassured.RestAssured.*;

import java.io.File;

public class _7_Jira_AddIssue_AddAttachment {

	
	@Test
	public void JiraApiTest() {
		RestAssured.baseURI="https://amitsharma41095.atlassian.net/";
		
		//Add issue - extract issue id
		String CreateIssueResponse = given().header("Content-Type","application/json")
			.header("Authorization","Basic YW1pdHNoYXJtYTQxMDk1QGdtYWlsLmNvbTpBVEFUVDN4RmZHRjAxVVowSEx0eks3SGxGRk9RU1BRSEpMNmFvLWRBS3RTLXo5dTRaWE80MmVaSzZBb2diUFZpSlI3MHl6WVFVbEdOWHlpZXRuU2FpWS02N0FTNHNscVJnMUNFWmlyUG5YTTBZcnFSdi1ZWVlfd1pMbXNSOXpjWE9KWWNjYmc1TDJ2ZktFcDRKRURoSXp5ZDlMTWhZUE9zRGRKWmJUTkJaaTFSMWdtS2tsQ0MybVU9RTMxNDBDQTc=")
			.body("{\r\n"
					+ "    \"fields\":{\r\n"
					+ "        \"project\":{\r\n"
					+ "            \"key\":\"SCRUM\"\r\n"
					+ "        },\r\n"
					+ "        \"summary\":\"My first Automation Test (Java Rest assured)\",\r\n"
					+ "        \"issuetype\":{\r\n"
					+ "            \"name\":\"Bug\"\r\n"
					+ "        }\r\n"
					+ "    }\r\n"
					+ "}")
			.log().all()
		.when().post("rest/api/3/issue")
		.then().log().all().assertThat().statusCode(201).extract().response().asString();
		
		JsonPath js = new JsonPath(CreateIssueResponse);
		String issueId = js.getString("id");
		String issueKey = js.getString("key");
		
		System.out.println("issue id :: "+issueId);
		System.out.println("issue Key :: "+issueKey);
		
		//Add comment
		given().pathParam("key", issueId)
			.header("X-Atlassian-Token","no-check")
			.header("Authorization","Basic YW1pdHNoYXJtYTQxMDk1QGdtYWlsLmNvbTpBVEFUVDN4RmZHRjAxVVowSEx0eks3SGxGRk9RU1BRSEpMNmFvLWRBS3RTLXo5dTRaWE80MmVaSzZBb2diUFZpSlI3MHl6WVFVbEdOWHlpZXRuU2FpWS02N0FTNHNscVJnMUNFWmlyUG5YTTBZcnFSdi1ZWVlfd1pMbXNSOXpjWE9KWWNjYmc1TDJ2ZktFcDRKRURoSXp5ZDlMTWhZUE9zRGRKWmJUTkJaaTFSMWdtS2tsQ0MybVU9RTMxNDBDQTc=")
			.multiPart("file",new File("C:\\Users\\amisharm49\\eclipse-workspace_new\\RestAPIBasics\\src\\test\\java\\files\\sunrise.png"))
		
		.when().post("rest/api/3/issue/{key}/attachments")
		.then().assertThat().statusCode(200);
		
		//Add comment
		
		
		//delete issue
		
		
		
	}
	
}
