package javaBasedQuestions;

import java.util.HashMap;

public class CountFrequencyOfSpecialCharacter {

	public static void main(String[] args) {
		String input = "abs#@# abc !";
		char[] characters=input.toCharArray();
		
		HashMap<Character,Integer> specialCharacterFrequencyMap = new HashMap<>();
		
		for(char keys:characters) {
			
			
		//	if(!((keys>='a' && keys<='z')||(keys>='A'&& keys<='Z')||(keys>='0'&& keys<='9')||(keys==' ')))
			if(!Character.isLetterOrDigit(keys) && keys!=' ') {
				specialCharacterFrequencyMap.put(keys, specialCharacterFrequencyMap.getOrDefault(keys, 0)+1);
			}
			
			
		}
		
	for(char c:specialCharacterFrequencyMap.keySet()) {
		System.out.println(c+" "+specialCharacterFrequencyMap.get(c));
	}
		
		
		
		
	}

}
