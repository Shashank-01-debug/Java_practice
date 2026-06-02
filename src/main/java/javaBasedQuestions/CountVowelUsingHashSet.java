package javaBasedQuestions;

import java.util.HashSet;

public class CountVowelUsingHashSet {

	public static void main(String[] args) {


		String input = "hello world";
		int count = 0;

		HashSet<Character> set = new HashSet<>();

		set.add('a');
		set.add('e');
		set.add('i');
		set.add('o');
		set.add('u');
		set.add('A');
		set.add('E');
		set.add('I');
		set.add('O');
		set.add('U');
		
		
		for(int index=0;index<input.length();index++) {
			
			if(set.contains(input.charAt(index))) {
				count++;
			}
			
			
		}
		
		System.out.println("total number of vowels present in String are..."+count);

	}

}
