package javaBasedQuestions;

import java.util.HashMap;

public class CountFrequencyOfCharacter {

	public static void main(String[] args) {

		
		String input = "madam";
		char[] characters = input.toCharArray();

		HashMap<Character, Integer> countMap = new HashMap<>();

		for (char keys : characters) {
			
			countMap.put(keys, countMap.getOrDefault(keys, 0)+1);

		}
		
	for(char c:countMap.keySet()) {
		System.out.println(c+":"+countMap.get(c));
	}

	}

}
