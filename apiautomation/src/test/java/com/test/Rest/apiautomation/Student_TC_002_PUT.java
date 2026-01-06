package com.test.Rest.apiautomation;



import org.testng.Assert;
import org.testng.annotations.Test;

import com.test.commans.CreatePost;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;




public class Student_TC_002_PUT {
	String endPoint = "https://thetestingworldapi.com";
	int studentId ;
	Response response;
	
	@Test(priority =1)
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
	//put
	@Test(priority =2)
	public void updateStudenData() {
	
	CreatePost cPost = new CreatePost();	
	cPost.setId(studentId);
	cPost.setFirst_name("QA");
	cPost.setMiddle_name("");
	cPost.setLast_name("AUTOMATION ENGINEER");
	cPost.setDate_of_birth("18-01-1992");
	
	response =  RestAssured.given()
	           .contentType(ContentType.JSON)
	           .baseUri(endPoint)
	           .body(cPost)
	           .when()
	           .put("api/studentsDetails/" +studentId)
	           .then()
	           .statusCode(200)
	           .extract()
	           .response();
	
	System.out.println("Response: " + response.asPrettyString());
	boolean status =  response.jsonPath().getBoolean("status");
	String message =response.jsonPath().getString("msg");
	
	Assert.assertEquals(status, true);
	Assert.assertEquals(message, "update  data success");
	
	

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