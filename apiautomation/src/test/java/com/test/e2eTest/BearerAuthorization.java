package com.test.e2eTest;

import static io.restassured.RestAssured.config;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import com.test.payload.Payload_Test_001;
import io.restassured.RestAssured;
import io.restassured.config.LogConfig;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import java.util.List;
import java.util.Map;

public class BearerAuthorization {

	// What is Request Specification?
	/*** 
	  ✅ What is Request Specification?
A RequestSpecification is an interface in REST Assured that represents the specification of a request.
 It acts as a blueprint for HTTP requests, where you can set:

Base URI / Base Path
Headers
Query Parameters
Authentication
Content Type
Body

Once defined, you can reuse it for multiple requests instead of repeating the same configuration.

   ✅ Why use Request Specification?

Avoid redundancy: Common configurations are written once.
Improves readability: Tests become cleaner.
Easy maintenance: Change in one place reflects everywhere. **/
	
//blacklistHeader?
	/***
	 * blacklistHeader is a method in REST Assured that allows you to exclude specific headers from being logged 
	 * when you use logging features like .log().all() or .log().headers(). 
	 * This is useful when you have sensitive information in headers (e.g., Authorization, API-Key) that you don't want to expose in logs.

✅ Why use blacklistHeader?

Prevents sensitive data from appearing in logs.
Helps maintain security and compliance.
Keeps logs clean and readable.
	 */
	RequestSpecification requestSpecification;
	@BeforeClass
	public void beforeClass() {
		String bearerToken ="Bearer 8e223bc180f0c5c1007b621a9ac4583eb7b283030a4ff093218b2308a96b0d1f";
		 requestSpecification = RestAssured.given()
		 	       .log().all()
		 	       .baseUri("https://gorest.co.in")
		           .contentType(ContentType.JSON)
		           .header("Authorization",bearerToken)	
		           .config(config.logConfig(LogConfig.logConfig().blacklistHeader("Authorization")))
		           .log().all()
		           .header("Content-Type" , "application/json")	;
		
		
	}
	

	@Test(priority = 1)
	public void authorization_TC_001() {
		//Request Specification 
		//Blacklist header        
				
		//given().spec(requestSpecification)
		Response response = given().spec(requestSpecification)
				   .body(Payload_Test_001.addusercredentilas())
		           .when()
		           .post("/public/v2/users")
		           .then().log().all()
		           .extract()
		           .response();
		System.out.println("Response ....:" +response.asPrettyString());       
		                    
}
	
	@Test(priority = 2)
	public void authorization_TC_002() {
		//Request Specification 
		//Blacklist header
		
				        
				
		//given().spec(requestSpecification)
		Response response = given().spec(requestSpecification)
				   .body(Payload_Test_001.addusercredentilas())
		           .when()
		           .post("/public/v2/users")
		           .then().log().all()
		           .extract()
		           .response();
		System.out.println("Response ....:" +response.asPrettyString());
		String name = response.jsonPath().getString("name");
		Assert.assertEquals(name, "John Dsouza");
}
	@Test(priority = 3)
	public void authorization_TC_003() {
		//Request Specification 
		//Blacklist header
		
				        
				
		//given().spec(requestSpecification)
		Response response = given().spec(requestSpecification)	
				   .body(Payload_Test_001.addusercredentilas())
		           .when()
		           .post("/public/v2/users")
		           .then().log().all()
		           .extract()
		           .response();
		System.out.println("Response ....:" +response.asPrettyString());
		boolean email = response.jsonPath().getString("email") != null;
		Assert.assertEquals(email, true);
}
	@Test(priority = 4)
	public void authorization_TC_004() {
		//Request Specification 
		//Blacklist header
		
				        
				
		//given().spec(requestSpecification)
		Response response = given().spec(requestSpecification)	
				   .body(Payload_Test_001.addusercredentilas())
		           .when()
		           .post("/public/v2/users")
		           .then().log().all()
		           .extract()
		           .response();
		System.out.println("Response ....:" +response.asPrettyString());
		String gender = response.jsonPath().getString("gender");
		Assert.assertEquals(gender, "male");
}
	@Test(priority = 5)
	public void authorization_TC_005() {
		//Request Specification 
		//Blacklist header
		
				        
				
		//given().spec(requestSpecification)
		Response response = given().spec(requestSpecification)	
				   .body(Payload_Test_001.addusercredentilas())
		           .when()
		           .post("/public/v2/users")
		           .then().log().all()
		           .extract()
		           .response();
		System.out.println("Response ....:" +response.asPrettyString());
		String status = response.jsonPath().getString("status");
		Assert.assertEquals(status, "active");
}
	@Test
	public void listUsers_TC_006() {
		
		
		Response response = given().spec(requestSpecification)		 	       
		           .when()
		           .get("/public/v2/users")
		           .then()
		           .log().all()
		           .extract().response();
		
		System.out.println("User list Response ....:" +response.asPrettyString());
		
		/*** Get that particular matching from array object
		 * assert that the JSON response contains an object with
		 *  "id": 8256250 using REST Assured combined with Java Streams and Lambda expressions.
		 */
		
		

		   // Extract JSON array as List of Maps
		        List<Map<String, Object>> users = response.jsonPath().getList("$");

		        // Assert using Java Stream and Lambda
		        boolean idExists = users.stream()
		                .anyMatch(user -> user.get("id").equals(8258369));

		        Assert.assertEquals(idExists, false);
		              

		     

		        
		
		
		
	}
}
