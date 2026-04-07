package tests;

import static io.restassured.RestAssured.given;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import files.Payload;
import io.restassured.path.json.JsonPath;

public class _5_Parametrize_POST_Delete {
	
	String book_id ="";
	
	//Data provider - having 3 book details
	@DataProvider(name="BookData")
	public Object[][] getData() {
		return new Object[][] {{"dsfad","4334"},{"dzxvz","3424"},{"XCXc","455435"}		};
	}
	
	@Test(dataProvider = "BookData")
	public void ParametrizeTest(String isbn, String aisle) {
		
		AddBook(isbn,aisle);
	}

	
	public void AddBook(String isbn, String aisle) {
		System.out.println(isbn + " | "+ aisle);
		
		
	}
	
	
	
	
}
