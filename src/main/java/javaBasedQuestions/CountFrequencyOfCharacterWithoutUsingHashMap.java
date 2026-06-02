package javaBasedQuestions;

public class CountFrequencyOfCharacterWithoutUsingHashMap {

	public static void main(String[] args) {
		
		String input = "abccaa";
		char[] characters =input.toCharArray();
		int frequency[]= new int[256];
		//represents ASCII value from 0-256
		
		
		for(char current:characters) {
			
		 frequency[current]++;
			
				
		}
		
		for(int i=0;i<frequency.length-1;i++) {
			
			if(frequency[i]>0) {
				System.out.println((char) i+"-->"+frequency[i]);
				//so that ascii value of character represent in characters only.
			}
			
		}
		
		

		

	}

}
