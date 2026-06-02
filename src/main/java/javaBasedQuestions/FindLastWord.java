package javaBasedQuestions;

public class FindLastWord {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		String input="          hello        world     ";
		int count=0;
		input=input.trim();
		
		char[] inputArray=input.toCharArray();
		
		for(int i=inputArray.length-1;i>=0;i--) {
			
			if(inputArray[i]!=' ') {
				count++;
				
			}
			
			else {
				if(count>0) {
					System.out.println(count);
					break;
				}
			}
			
			
			
		}
		
	}

}
