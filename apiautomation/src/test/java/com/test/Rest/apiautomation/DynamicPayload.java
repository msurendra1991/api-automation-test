package com.test.Rest.apiautomation;

import java.util.List;
import java.util.Map;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import utils.JSONConversion;

public class DynamicPayload {
	
	
	

@Test
public void postTestWithDynamicPayload() {
    Map<String, Object> payload = JSONConversion.createPostPayloads(
        "Apple MacBook Pro 16", 2019, 1849.99, "Intel Core i9", "1 TB");

    Response response = RestAssured.given()
        .baseUri("https://api.restful-api.dev")
        .contentType(ContentType.JSON)
        .body(payload)
        .when()
        .post("/objects")
        .then()
        .statusCode(200)
        .extract()
        .response();

    System.out.println("Response: " + response.asString());
    
   int year = response.jsonPath().getInt("data.year");
    Assert.assertEquals(year, 2019);
}


}
