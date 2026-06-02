package javaBasedQuestions;

import java.util.HashSet;
import java.util.LinkedHashSet;

public class RemoveDuplicateCharacterFromString {

	public static void main(String[] args) {
		
		String input ="shashank";
		char[] charArray = input.toCharArray();
		//o/p = shank;
		
	//	String result="";
		StringBuilder sb = new StringBuilder();
		LinkedHashSet<Character> set  = new LinkedHashSet<>();
				
		for(char ch:charArray) {
			
				if(set.add(ch)) {
					sb.append(ch);
				}	
				
		}
		
		System.out.println(sb);
		
	}

}
