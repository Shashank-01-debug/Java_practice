package javaBasedQuestions;

import java.util.HashSet;

public class PangramCheckUsingSet {
	
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String input = "The quick brown fox jumps over the lazy dog";
		
		boolean result=checkPangram(input);
		if(result) {
			System.out.println("pangram");
		}
		else {
			System.out.println("No pangram!");
		}

	}

	private static boolean checkPangram(String input) {
		
		HashSet<Character> pangramSet = new HashSet<>();
		char[] characters =input.toLowerCase().toCharArray();
		
		
		for(char ch:characters) {
			
			if(Character.isLetter(ch)) {
				pangramSet.add(ch);
			}
			
		}
		
		if(pangramSet.size()==26) {
			return true;
		}
		
		
		
	return false;
		
		
		
	}

}
