package com.test.payload;

import java.util.LinkedHashMap;
import java.util.Map;

public class Payload_Test_001 {
	public static Map<String, String> addusercredentilas()
	{
		Map<String,String> mp=new LinkedHashMap<String,String>();
		mp.put("name", "John Dsouza");
		mp.put("gender", "male");
		 String email="John" +Math.random()+"Dsouza"+"@gmail.com";
		mp.put("email", email);
		mp.put("status", "active");
		return mp;


	}
	
	public static Map<String, String> addusercredentila()
	{
		Map<String,String> mp=new LinkedHashMap<String,String>();
		mp.put("name", "Tenali Ramakrishna");
		mp.put("gender", "male");
		 String email="Tenali" +Math.random()+"Ramakrishna"+"@gmail.com";
		mp.put("email", email);
		mp.put("status", "active");
		return mp;


	}

	public static Map<String, String> updateUserData()
	{
		Map<String,String> mp=new LinkedHashMap<String,String>();
		mp.put("name", "QA engineeer");
		mp.put("gender", "male");
		 String email="Test" +Math.random()+"Ramakrishna"+"@gmail.com";
		mp.put("email", email);
		mp.put("status", "active");
		return mp;


	}

}
