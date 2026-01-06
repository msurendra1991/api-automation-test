package utils;

import java.util.Arrays;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class CountOccurrencesCharacter {
	
	public static void main(String[] args) {
		
		String input ="Surendra Mulumudi";
		Map<String, Long> ouput = Arrays.stream(input.split(""))				
				.collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
	     System.out.println("output  " +ouput);
	}

}


