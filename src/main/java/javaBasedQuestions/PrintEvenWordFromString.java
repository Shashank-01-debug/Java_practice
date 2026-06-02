package javaBasedQuestions;

public class PrintEvenWordFromString {

	public static void main(String[] args) {
		
		
		String input ="sky is blue and vast";
		String[] words = input.split(" ");
		
		for(String word:words) {
			if(word.length()%2==0) {
				
				System.out.println(word);
			}
		}

	}

}
