package utils;

import java.util.HashMap;
import java.util.Map;

public class VowelCounter {
	
	public static void main(String[] args) {
		
		String input ="Surendra Mulumudi";
		input =input.toLowerCase();
		
		char[] charray = input.toCharArray();
		
		Map<Character, Integer> vowelCount = new HashMap<>();
		vowelCount.put('a', 0);
		vowelCount.put('e', 0);
		vowelCount.put('i', 0);
		vowelCount.put('o', 0);
		vowelCount.put('u', 0);
		
		for(char ch : charray) {
			if(vowelCount.containsKey(ch)) {
				vowelCount.put(ch, vowelCount.get(ch)+1);
			}
		}
		
		for(Map.Entry<Character, Integer> entry : vowelCount.entrySet())
		{
			System.out.println("Vowel occurrences: " + entry.getKey() + " : " + entry.getValue());
		}
		
	}

}
