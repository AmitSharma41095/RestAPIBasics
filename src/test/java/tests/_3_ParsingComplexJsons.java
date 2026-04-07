package tests;

import org.testng.Assert;

import io.restassured.path.json.JsonPath;

public class _3_ParsingComplexJsons {

	public static void main(String[] args) {
		

		JsonPath js = new JsonPath(jsonPayload());
		
//		1. Print No of courses returned by API
//		2. Print Purchase Amount
//		3. Print Title of the first course
//		4. Print All course titles and their respective Prices
//		5. Print no of copies sold by RPA Course
//		6. Verify if Sum of all Course prices matches with Purchase Amount
		
		System.out.println("1. Print No of courses returned by API : "+ js.getInt("courses.size()"));
		
		System.out.println("2. Print Purchase Amount : "+ js.getInt("dashboard.purchaseAmount"));
		
		System.out.println("3. Print Title of the first course : "+ js.get("courses[0].title"));
		
		System.out.println("4. Print All course titles and their respective Prices : ");
		for(int i=0; i< js.getInt("courses.size()"); i++) {
			System.out.println("Title at "+ i + " : "+ js.get("courses["+i+"].title") + " , price is : "+ js.get("courses["+i+"].price"));
		}
		
		System.out.println("5. Print no of copies sold by RPA Course : ");
		for(int i=0; i< js.getInt("courses.size()"); i++) {
			String courseTitle = js.get("courses["+i+"].title").toString();
			if(courseTitle.equals("RPA")) {
				System.out.println("Title at "+ i + " : "+ js.get("courses["+i+"].title") + " , price is : "+ js.get("courses["+i+"].price"));
			}
		}
		
		System.out.println("6. Verify if Sum of all Course prices matches with Purchase Amount");
		
		int sum =0;
		for(int i=0; i< js.getInt("courses.size()"); i++) {
			String courseTitle = js.get("courses["+i+"].title").toString();
			int price = js.getInt("courses["+i+"].price");
			int copies = js.getInt("courses["+i+"].copies");
			sum = sum + price*copies;
		}
		System.out.println("Sum of all courses (prices * copies) : "+ sum);
		System.out.println("Purachase amount : "+js.getInt("dashboard.purchaseAmount"));
		Assert.assertEquals(js.getInt("dashboard.purchaseAmount"), sum);
		
		
	}

	
	public static String jsonPayload() {
		return "{\r\n" + 
				"  \"dashboard\": {\r\n" + 
				"    \"purchaseAmount\": 1162,\r\n" + 
				"    \"website\": \"rahulshettyacademy.com\"\r\n" + 
				"  },\r\n" + 
				"  \"courses\": [\r\n" + 
				"    {\r\n" + 
				"      \"title\": \"Selenium Python\",\r\n" + 
				"      \"price\": 50,\r\n" + 
				"      \"copies\": 6\r\n" + 
				"    },\r\n" + 
				"    {\r\n" + 
				"      \"title\": \"Cypress\",\r\n" + 
				"      \"price\": 40,\r\n" + 
				"      \"copies\": 4\r\n" + 
				"    },\r\n" + 
				"    {\r\n" + 
				"      \"title\": \"RPA\",\r\n" + 
				"      \"price\": 45,\r\n" + 
				"      \"copies\": 10\r\n" + 
				"    },\r\n" + 
				"     {\r\n" + 
				"      \"title\": \"Appium\",\r\n" + 
				"      \"price\": 36,\r\n" + 
				"      \"copies\": 7\r\n" + 
				"    }\r\n" + 
				"    \r\n" + 
				"    \r\n" + 
				"    \r\n" + 
				"  ]\r\n" + 
				"}\r\n" + 
				"";
		
	}
}
