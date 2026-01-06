package com.test.e2eTest;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.config.LogConfig;
import io.restassured.response.Response;

//Static imports for Rest assured
import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;
import static org.junit.Assert.assertThat;


public class  APIKeyAuthentication {
	
	@Test
	public void restTest_001() {	
		// Method chaining 

		
		
		Response response= given().log().all()
						.baseUri("https://api.openweathermap.org")
						.queryParam("q", "Delhi")
						.queryParam("appid", "4c834f2c753226cb4953a66effe44611")
						.config(config.logConfig(LogConfig.logConfig().blacklistHeader("appid")))
						.when().get("data/2.5/weather")
						.then()
						.log().all()
						.assertThat().statusCode(200)
						.extract().response();
				System.out.println("Response " +response.asPrettyString());
		String description = response.jsonPath().getString("weather[0].description");
		Assert.assertEquals(description, "haze");
		assertThat(description, equalTo("haze"));
				
	}

}
