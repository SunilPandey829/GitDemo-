package day1;

import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import java.util.HashMap;

/*given()
 prerequisites like 
 content type,ste cookies,add auth,add parm, set header info
 
when()
request type like 
get, post,put delete

then()
validation like 
status code,extract response,extract header cookies & response body
*/

public class HTTPRquest {
	int id;
	@Test(priority=1)
	void getUser() {
		given()
		.header("x-api-key", "reqres-free-v1")
				.when().get("https://reqres.in/api/users?page=2")

				.then().statusCode(200).body("page", equalTo(2)).log().all();
	}

	@Test(priority=2)
	void createUser()
	
	{
		HashMap data= new HashMap();
		data.put("name", "Sunil");
		data.put("job", "QC Engg");
		
		
       id=given()
        .header("x-api-key", "reqres-free-v1")
        .contentType("application/json")
        .body(data)
		
		.when()
		.post("https://reqres.in/api/users")
		.jsonPath().getInt("id")
		;
		/*
		 * .then() .statusCode(201) .log().all();
		 */
	}
	@Test(priority=3,dependsOnMethods= {"createUser"})
	void updateUser()
	{
		HashMap data= new HashMap();
		data.put("name", "nikhil");
		data.put("job", "MB qc");
		
		
       given()
        .header("x-api-key", "reqres-free-v1")
        .contentType("application/json")
        .body(data)
		
		.when()
		.put("https://reqres.in/api/users/"+id)
		
		
		.then()
		.statusCode(200)
		.log().all();
		
	}
	
	@Test(priority=4)
	void PartialUpdate()
	{
		HashMap data= new HashMap();
		data.put("job", "Software engineer");
		
		
       given()
        .header("x-api-key", "reqres-free-v1")
        .contentType("application/json")
        .body(data)
		
		.when()
		.patch("https://reqres.in/api/users/"+id)
		
		
		.then()
		.statusCode(200)
		.log().all();
		
	}
	
	
	@Test(priority=5,dependsOnMethods= {"createUser"})
	
	void deleteUser()
	{
		
		 given()
	        .header("x-api-key", "reqres-free-v1")
	        .contentType("application/json")
	     
			
			.when()
			.delete("https://reqres.in/api/users/"+id)
			
			
			.then()
			.statusCode(204)
			.log().all();
		
	}
	
	
	
	

}
