package com.test.Rest.apiautomation;

import java.util.HashMap;
import java.util.Map;

import org.junit.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class Student_TC_004_POST {
	String endPoint = "https://thetestingworldapi.com";
	int studentId ;
	Response response;
	@Test
	public void addStudentDetails() {

		Map<String, Object> payload = new HashMap<String, Object>();
		payload.put("first_name", "RestAssured");
		payload.put("middle_name", "");
		payload.put("last_name", "Automation");
		payload.put("date_of_birth", "11-03-2002");

	response = RestAssured.given().baseUri(endPoint).contentType(ContentType.JSON).body(payload).when()
				.post("/api/studentsDetails").then().statusCode(201).extract().response();

		System.out.println("Response: " + response.asPrettyString());
		studentId = response.jsonPath().getInt("id");

		System.out.println("StudentId " + studentId);
		Assert.assertEquals(201, 201);

	}

}
