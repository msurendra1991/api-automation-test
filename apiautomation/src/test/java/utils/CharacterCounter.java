package utils;

import java.util.HashMap;
import java.util.Map;

public class CharacterCounter {
	
	public static void main(String[] args) {
		String input =" Welcome my world";
		Map<Character, Integer> cout = new HashMap<Character, Integer>();
		char[] charArray  = input.toCharArray();
		for(char ch : charArray) {
			cout.put(ch, cout.getOrDefault(charArray, 0)+1);
		}
		
		for(Map.Entry<Character, Integer> entry : cout.entrySet()){
			
			if(entry.getValue()>=1) {
			
			System.out.println("Charaters "+ entry.getKey() + " : " +entry.getValue());
			}
			
		}
	}

}
