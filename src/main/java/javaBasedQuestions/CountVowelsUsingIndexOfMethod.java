package javaBasedQuestions;

public class CountVowelsUsingIndexOfMethod {

	public static void main(String[] args) {

		
		String input ="HellO worldEE";
		input= input.toLowerCase();
		String vowels = "aeiou";
		int count=0;
		
		for(int i=0;i<input.length();i++) {
			
			if(vowels.indexOf(input.charAt(i))!=-1) {
				
				count++;
				
			}
			
		}
		
		System.out.println("total number of vowels are:"+count);
	}

}
