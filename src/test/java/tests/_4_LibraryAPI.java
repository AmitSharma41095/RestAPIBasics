package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import files.Payload;
import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;

import static io.restassured.RestAssured.*;

import java.util.Random;

public class _4_LibraryAPI {
	String book_id ="";

	@Test
	public void E2E_Library_Test() {
		RestAssured.baseURI="http://216.10.245.166";
		
		System.out.println("********** Add Book **********************");
		AddBook();
		System.out.println("********** Get Book **********************");
		GetBook();
		System.out.println("********** Delete Book **********************");
		DeleteBook();
	}
	
	
	
	public void AddBook() {
		String addBookResponse = given().log().all().header("Content-Type","application/json")
				.body(Payload.AddBook("absfgdft", "12908"))
		.when().post("/Library/Addbook.php")
		.then().assertThat().statusCode(200)
			.extract().response().asString();
		
		System.out.println("Add book resonse : "+ addBookResponse);
		JsonPath js = new JsonPath(addBookResponse);
		book_id = js.getString("ID");
		System.out.println(book_id);
	}
	
	public void GetBook() {
		String getBookResponse = given().log().all().queryParam("ID", book_id)
		.when().get("/Library/GetBook.php")
		.then().assertThat().statusCode(200)
			.extract().response().asString();
		
		System.out.println("Get book resonse : "+ getBookResponse);
		JsonPath js = new JsonPath(getBookResponse);
		System.out.println("Book Name :"+js.getString("book_name"));
		System.out.println("Aisle :"+js.getString("aisle"));
		System.out.println("Isbn :"+js.getString("isbn"));
	}
	
	public void DeleteBook() {
		String deleteBookResponse = given().log().all().header("Content-Type","application/json")
				.body(Payload.DeleteBook(book_id))
		.when().delete("/Library/DeleteBook.php")
		.then().assertThat().statusCode(200)
			.extract().response().asString();
		
		System.out.println("Delete book resonse : "+ deleteBookResponse);
		JsonPath js = new JsonPath(deleteBookResponse);
		String message = js.getString("msg");
		System.out.println("Deletion message :"+ message);
		Assert.assertEquals(message, "book is successfully deleted");
	}
	
	
}
