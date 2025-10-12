package day2;

import static io.restassured.RestAssured.given;

import org.testng.annotations.Test;

import files.ReusableMethods;
import files.payload;
import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;

public class test {
	@Test
	public void addBook()
	{
		RestAssured.baseURI="https://rahulshettyacademy.com";
		String response= given().header("Content-Type","text/plain").body(payload.addbook()).
		when()
		.post("/Library/Addbook.php")
		.then().log().all().assertThat().statusCode(200)
		.extract().response().asString();
		JsonPath js=ReusableMethods.rawToJson(response);
		String id=js.get("ID");
		System.out.println(id);
	}
}
