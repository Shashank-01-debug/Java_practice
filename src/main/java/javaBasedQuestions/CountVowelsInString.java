package javaBasedQuestions;

public class CountVowelsInString {

	public static void main(String[] args) {
		
		
		String input = "HEllo worldeE";
	char[] characters =	input.toLowerCase().toCharArray();
	int count=0;
	
	
	for(char ch:characters) {
		
		if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u') {
			count++;
		}
	}
	
	
	System.out.println("total number of vowels are:"+count);

	}

}
