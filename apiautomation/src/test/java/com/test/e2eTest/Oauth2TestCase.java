package com.test.e2eTest;

import org.testng.Assert;
import org.testng.annotations.Test;


import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;

import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import java.io.IOException;
import java.util.Map;
public class Oauth2TestCase {
	String access_token;
	@Test(priority=1)
	public void getAccessToken()
	{
String client_username="Af5-qFspSxMooMrtyQQZvmlQG_gX47dOxdSC7UWjaZCbj1H04rTZq6e68Yga0VEVfKeoXlcxTT6_XYmm";
String client_secretid="EDXzzBqRf0lhrv9JJmtTFUGeWKHZJ6kkogmwnkevswX84gylpo4W51chh7WVYlQDu5W04FS51Xh_nCU8";
		RestAssured.baseURI="https://api-m.sandbox.paypal.com";
		String response= given().log().all().auth().preemptive()
				.basic(client_username,client_secretid).param("grant_type","client_credentials")
				.when().post("v1/oauth2/token")

		.then().log().all().extract().response().asPrettyString();
		System.out.println(response);

		JsonPath js= new JsonPath(response);
		access_token=js.getString("access_token");
		System.out.println("***********");
		System.out.println(access_token);
		System.out.println("***********");
	}


	@Test(priority=2)
	public void getProtectedResource() throws IOException
	{
		RestAssured.baseURI="https://api-m.sandbox.paypal.com";
	Response response2=	given().log().all()
		.queryParam("page", 3)
		.queryParam("page_size", 4)
		.queryParam("total_count_requiredpage", "true")
		.auth().oauth2(access_token)
		.when().get("/v1/invoicing/invoices")
		.then().log().all().extract().response();
	System.out.println("Response .. " +response2.asPrettyString());
		String methodName =	response2.jsonPath().getString("links[0].method");
		System.out.println("methodName .. " +methodName);
		Assert.assertEquals("GET", methodName);
		
		
		String response23=	given().log().all()
				.queryParam("page", 3)
				.queryParam("page_size", 4)
				.queryParam("total_count_requiredpage", "true")
				.auth().oauth2(access_token)
				.when().get("/v1/invoicing/invoices")
				.then().log().all().extract().response().asPrettyString();
		


		ObjectMapper mapper = new ObjectMapper();
        JsonNode root = mapper.readTree(response23);

        JsonNode links = root.get("links");
        for (JsonNode link : links) {
            String method = link.get("method").asText();
            if (!"GET".equals(method)) {
                throw new AssertionError("Expected GET but found: " + method);
            }
        }

        System.out.println("All methods are GET ✅");
    }



	
}
