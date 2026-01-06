package utils;

import java.util.HashMap;
import java.util.Map;

import com.fasterxml.jackson.databind.ObjectMapper;

public class JSONConversion {

	
	/*
	 * public static String jsonPayload() { String jsonPayloadData =
	 * createPostPayload("Apple MacBook Pro 16", 2019, 1849.99, "Intel Core i9",
	 * "1 TB");
	 * 
	 * return jsonPayloadData; }
	 */

	

public static Map<String, Object> createPostPayloads(
        String name,
        int year,
        double price,
        String cpuModel,
        String hardDiskSize) {

    Map<String, Object> data = new HashMap<>();
    data.put("year", year);
    data.put("price", price);
    data.put("CPU model", cpuModel);
    data.put("Hard disk size", hardDiskSize);

    Map<String, Object> payload = new HashMap<>();
    payload.put("name", name);
    payload.put("data", data);

    return payload;
}

}
