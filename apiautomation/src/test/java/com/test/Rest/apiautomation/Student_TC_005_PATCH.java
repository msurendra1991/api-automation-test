package com.test.Rest.apiautomation;

import java.util.HashMap;
import java.util.Map;

import org.junit.Assert;
import org.testng.annotations.Test;

import com.test.commans.CreatePost;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class Student_TC_005_PATCH {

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
	public void patchStudent() {
		
		CreatePost cPost = new CreatePost();
		cPost.setDate_of_birth("19-01-1999");
		
		response = RestAssured.given()
		           .contentType(ContentType.JSON)
		           .baseUri(endPoint)
		           .body(cPost)
		           .when()
		           .put("api/studentsDetails/" +studentId)
		           .then()
		           .statusCode(400)
		           .extract()
		           .response();
		           		
		System.out.println("Response: " + response.asPrettyString());
		           		
		
				
		
	}
	@Test(priority = 3)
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
	
	
}
