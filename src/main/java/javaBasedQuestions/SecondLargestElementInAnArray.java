package javaBasedQuestions;

public class SecondLargestElementInAnArray {

	public static void main(String[] args) {
		
		int[] a = {1,3,2,7,5,15};
		int largest       = Integer.MIN_VALUE;
		int secondLargest = Integer.MIN_VALUE;
		
		for(int num:a) {
			
			if(num>largest) {
				
				secondLargest=largest;
				largest=num;
			}
			
			else if(secondLargest<num && secondLargest!=largest) {
				
				secondLargest=num;
				
			}
			
			
		}
		
		System.out.println("second largest number in array: "+secondLargest);
		
		


	}

}
