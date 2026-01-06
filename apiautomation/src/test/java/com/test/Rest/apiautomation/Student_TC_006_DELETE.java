package com.test.Rest.apiautomation;

import java.util.HashMap;
import java.util.Map;

import org.junit.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class Student_TC_006_DELETE {
	
	String endPoint = "https://thetestingworldapi.com";
	int studentId;
	Response response;

	@Test(priority = 1)
	public void addStudentDetails() {

		Map<String, Object> payload = new HashMap<String, Object>();
		payload.put("first_name", "surendra");
		payload.put("middle_name", "");
		payload.put("last_name", "Mulumudi");
		payload.put("date_of_birth", "11-03-2002");

	response = RestAssured.given().baseUri(endPoint).contentType(ContentType.JSON).body(payload).when()
				.post("/api/studentsDetails").then().statusCode(201).extract().response();

		System.out.println("Response: " + response.asPrettyString());
		studentId = response.jsonPath().getInt("id");

		System.out.println("StudentId " + studentId);
		Assert.assertEquals(201, 201);

	}
	@Test(priority = 2)
	public void studentDataValidation() {

		response = RestAssured.given()
				.contentType(ContentType.JSON)
				.baseUri(endPoint).when()
				.get("api/studentsDetails/" +studentId)
				.then()
				.statusCode(200)
				.extract()
				.response();
		System.out.println("Response: " + response.asPrettyString());
		
		boolean status =response.jsonPath().getBoolean("status");
		int id = response.jsonPath().getInt("data.id");
		
		org.testng.Assert.assertEquals(status, true);
		org.testng.Assert.assertEquals(studentId, id);

	}
	
	@Test(priority = 3)
	public void deleteStudentData() {
		
		response=  RestAssured.given()
				   .contentType(ContentType.JSON)
				   .baseUri(endPoint)
				   .when()
				   .delete("api/studentsDetails/" +studentId)
				   .then()
				   .statusCode(200)
				   .extract()
				   .response();
		
		System.out.println("Response: " + response.asPrettyString());
		
		boolean status = response.jsonPath().getBoolean("status");
		String message = response.jsonPath().getString("msg");
		org.testng.Assert.assertEquals(status, true);
		org.testng.Assert.assertEquals(message, "Delete  data success");
		
		
		
	}
	
	@Test(priority = 4)
	public void studentDataValidations() {

		response = RestAssured.given()
				.contentType(ContentType.JSON)
				.baseUri(endPoint).when()
				.get("api/studentsDetails/" +studentId)
				.then()
				.statusCode(200)
				.extract()
				.response();
		System.out.println("Response: " + response.asPrettyString());
		
		
		  boolean status =response.jsonPath().getBoolean("status"); 
		 String message = response.jsonPath().getString("msg");
		  
		  org.testng.Assert.assertEquals(status, false);
		  org.testng.Assert.assertEquals(message, "No data Found");
		 

	}

}
