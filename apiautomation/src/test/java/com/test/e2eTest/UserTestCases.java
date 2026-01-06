package com.test.e2eTest;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.test.payload.Payload_Test_001;

import io.restassured.RestAssured;
import io.restassured.config.LogConfig;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import java.util.List;
import java.util.Map;

public class UserTestCases {
	RequestSpecification resquestSpecification;
	@BeforeClass 
	public void beforeClass() {
		String bearerToken ="Bearer 86c6dd17429182a23bf94a3fa19970f8d207c73ff31f3c89b4331324569fb6ff";
	     resquestSpecification = RestAssured.given()
	                  .log().all()
	                  .baseUri("https://gorest.co.in")
	                  .header("Authorization", bearerToken)
	                  .config(config.logConfig(LogConfig.logConfig().blacklistHeader("Authorization")))
	                  .log().all()
	                  .header("Content-Type", "application/json");
		
	}
	
	@Test
	public void createUser_TC_001() {                  
		    
	Response response =	given(resquestSpecification)
			.body(Payload_Test_001.addusercredentila())
		    .when()
		    .post("/public/v2/users")
		    .then()
		    .log().all()
		    .extract()
	        .response();
	System.out.println("Response ....:" +response.asPrettyString());
	
	String name = response.jsonPath().getString("name");	
	boolean email = response.jsonPath().getString("email") != null;	
	String gender = response.jsonPath().getString("gender");	
	String status = response.jsonPath().getString("status");
	
	Assert.assertEquals(name, "Tenali Ramakrishna");
	Assert.assertEquals(email, true);
	Assert.assertEquals(gender, "male");
	Assert.assertEquals(status, "active");
		    	
}
	
	@Test
	public void listUsers_TC_002() {
		
		Response response = given().spec(resquestSpecification)		 	       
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
		                .anyMatch(user -> user.get("id").equals(8257266));

		        Assert.assertTrue(idExists, "ID 8257266 should exist in the response");	
		        

		// Extract names and emails
        List<String> names = response.jsonPath().getList("name");
        List<String> emails = response.jsonPath().getList("email");

        // Check name existence
        boolean nameExists = false;
        for (String name : names) {
            if (name.equals("Tenali Ramakrishna")) {
                nameExists = true;
                break;
            }
        }

        // Check email existence
        boolean emailExists = false;
        for (String email : emails) {
            if (email.contains("Ramakrishna@gmail.com")) {
                emailExists = true;
                break;
            }
        }

        Assert.assertTrue(nameExists, "Name 'Tenali Ramakrishna' should exist");
        Assert.assertTrue(emailExists, "Email should contain 'Ramakrishna@gmail.com'");

		
		
	}
	
	@Test
	public void updateUser_TC_003() {                  
	    
	    
	    
	    Response response =	given(resquestSpecification)
	    		        .body(Payload_Test_001.updateUserData())
	    				.when()
	    				.put("/public/v2/users/8257266")
	    				.then()
	    				.extract()
	    				.response();
	    
	    System.out.println("User list Response ....:" +response.asPrettyString());  
	    
		
		
		
	}
	@Test
	public void afterUpdateListUsers_TC_004() {	
		
		Response response = given().spec(resquestSpecification)		 	       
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
		                .anyMatch(user -> user.get("id").equals(8257266));

		        Assert.assertTrue(idExists, "ID 8257266 should exist in the response");	
		        

		// Extract names and emails
        List<String> names = response.jsonPath().getList("name");
        List<String> emails = response.jsonPath().getList("email");

        // Check name existence
        boolean nameExists = false;
        for (String name : names) {
            if (name.equals("QA engineeer")) {
                nameExists = true;
                break;
            }
        }

        // Check email existence
        boolean emailExists = false;
        for (String email : emails) {
            if (email.contains("Ramakrishna@gmail.com")) {
                emailExists = true;
                break;
            }
        }

        Assert.assertTrue(nameExists, "Name 'QA engineeer' should exist");
        Assert.assertTrue(emailExists, "Email should contain 'Ramakrishna@gmail.com'");

		
		
	}
}
