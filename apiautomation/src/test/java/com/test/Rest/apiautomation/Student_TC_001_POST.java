package com.test.Rest.apiautomation;



import java.util.HashMap;
import java.util.Map;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.test.commans.CreatePost;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class Student_TC_001_POST {

	String endPoint = "https://thetestingworldapi.com";
	int studentId;
	Response response;
	
	@Test
	public void addStudentDetails() {

		


		CreatePost cPost = new CreatePost();
		cPost.setFirst_name("Test");
		cPost.setMiddle_name("");
		cPost.setLast_name("Engineer");
		cPost.setDate_of_birth("12-01-1119");
		
		response = RestAssured.given().baseUri(endPoint).contentType(ContentType.JSON).body(cPost).when()
				.post("/api/studentsDetails").then().statusCode(201).extract().response();

		System.out.println("Response: " + response.asPrettyString());
		studentId = response.jsonPath().getInt("id");

		System.out.println("StudentId " + studentId);
		Assert.assertEquals(201, 201);
	}
	
	
}
