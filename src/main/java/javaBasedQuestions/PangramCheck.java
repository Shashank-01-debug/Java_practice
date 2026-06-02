package javaBasedQuestions;

public class PangramCheck {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String input = "The quick brown fox jus over the lazy dog";
		input=input.toLowerCase();
		char[] characters = input.toCharArray();
		
		boolean result=checkPangram(input);
if(result==true) {
	System.out.println("string is pangram");
}
else {
	System.out.println("No pangram");
}
		
	}

	private static boolean checkPangram(String input) {
		
		if(input.length()<26) {
			return false;
		}
		
		for(char i='a';i<='z';i++) {
		if(input.indexOf(i)<0) {
			return false;
		}
		}
		
		return true;
		
	}

}
