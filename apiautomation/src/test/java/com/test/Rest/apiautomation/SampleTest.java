package com.test.Rest.apiautomation;

import java.util.List;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;


public class SampleTest {
	
	/*
	 * @Test public void test1() {
	 * 
	 * System.out.println("Test1");
	 * 
	 * Response response = (Response) RestAssured.given() .baseUri("") .when()
	 * .get("/") .then() .statusCode(200);
	 * 
	 * 
	 * 
	 * 
	 * }
	 */
	
	@Test
	public void postTest1() {
	    Response response = RestAssured.given()
	        .baseUri("https://api.restful-api.dev")
	        .when()
	        .get("/objects")
	        .then()
	        .statusCode(200)
	        .extract()
	        .response();

	    List<String> id = response.jsonPath().getList("id");
	    Assert.assertTrue(id.contains("1"));
	}
	
	@Test
	public void test2() {
	
		Response response =     RestAssured.given()
		           .baseUri("https://api.restful-api.dev")
		           .when()
		           .get("/objects")
		           .then()
		           .statusCode(200)
		           .extract()
		           .response();
		
		List<String>  name1 = response.jsonPath().getList("name");
		
		boolean testname =name1.stream().anyMatch(name-> "Apple iPhone 12 Pro Max".equals(name));
		Assert.assertTrue(testname);
		
	}
}
