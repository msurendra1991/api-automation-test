package com.test.Rest.apiautomation;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import utils.CreateExcelReader;

import static io.restassured.RestAssured.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ProductTest {

	
	String id ;
	 Response response;

    @DataProvider(name = "excelData")
    public Object[][] excelDataProvider() {
        return CreateExcelReader.getExcelData("src/test/java/testData/test_data.xlsx");
    }

    @Test(dataProvider = "excelData")
    public void testProductAPI(String productName, double year, double price, String processor, String storage) {
        Map<String, Object> payload = new HashMap<>();
        //payload.put("name", productName);
        payload.put("year", (int) year);
        payload.put("price", price);
        payload.put("cpuModel", processor);
        payload.put("hardDiskSize", storage);  
        
        Map<String, Object> payload1 = new HashMap<>();
        payload1.put("name", productName);
        payload1.put("data", payload);
       
        
        
        
         response = RestAssured.given()
                .baseUri("https://api.restful-api.dev")
                .contentType(ContentType.JSON)
                .body(payload1)
                .when()
                .post("/objects")
                .then()
                .statusCode(200)
                .extract()
                .response();

            System.out.println("Response: " + response.asString());
            
          

           //Extract nested year value
              int actualYear = response.jsonPath().getInt("data.year");

              //Validate against expected year
              Assert.assertEquals(actualYear, (int) year, "Year mismatch in nested JSON");
              
              id =response.jsonPath().getString("id");
              System.out.println("id: " + id);
              
                response=      RestAssured.given()
                .baseUri("https://api.restful-api.dev")
                .contentType(ContentType.JSON)
                .when()
                .get("/objects/" + id)
                .then()
                .statusCode(200)
                .extract()
                .response();
              System.out.println("Response: " + response.asString());
              
            //Extract nested year value
              String name = response.jsonPath().getString("name");
              System.out.println("name: " + name);
              

              //Validate against expected year
              Assert.assertEquals(name, (String) productName, "Year mismatch in nested JSON");
                

            
            
    }
}