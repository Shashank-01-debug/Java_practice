package javaBasedQuestions;

public class CountNumberOfChangingKeys {

	public static void main(String[] args) {

		String input = "abBcDdEa";
		input = input.toLowerCase();
		char[] characters = input.toCharArray();
		int count=0;
		char lastKey=characters[0];
		
		for(int i=1;i<input.length();i++) {
			
			char currentKey = characters[i];
			if(currentKey!=lastKey) {
				count++;
			}
			
			lastKey=currentKey;
			
			
		}
		
		System.out.println("total number of changing keys are:"+count);
		

	}

}
