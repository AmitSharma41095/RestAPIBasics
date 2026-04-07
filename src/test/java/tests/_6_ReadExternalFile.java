package tests;


import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

import org.testng.annotations.Test;

import io.restassured.path.json.JsonPath;

public class _6_ReadExternalFile {
	
	
	@Test
	public void ReadFileAndDisplayContent() throws IOException {
		
		//File object -> Bytes -> string (required for Body)
		
		byte[] allBytes = Files.readAllBytes(Paths.get("C:\\Users\\amisharm49\\eclipse-workspace_new\\RestAPIBasics\\src\\test\\java\\files\\ExternalJsonFile.json"));
		String content = new String(allBytes);
		System.out.println(content);
		
		JsonPath js = new JsonPath(content);
		String name = js.getString("name");
		String address = js.getString("address");
		System.out.println("Name :: "+name);
		System.out.println("Address :: "+address);
		
	}

}
