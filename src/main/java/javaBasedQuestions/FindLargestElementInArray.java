package javaBasedQuestions;

public class FindLargestElementInArray {

	public static void main(String[] args) {

		int[] numbers = {11,5,7,8,9,41,21};
		int maxNumber = Integer.MIN_VALUE;
		int minNumber = Integer.MAX_VALUE;
		
		
		
		for(int temp:numbers) {
		
			
			if(temp>maxNumber) {
				maxNumber=temp;
			}
			
			else if(temp<minNumber) {
				minNumber=temp;
			}
			
			
		}
		
	//	System.out.println(maxNumber);
	//	System.out.println(minNumber);
		
		System.out.println(findLargest(numbers));
		
		
		
	}
	
	
	
	public static int findLargest(int[] numbers) {
		
		//int[] numbers = {11,5,7,8,9,4};
		int large= numbers[0];
		
		for(int i=0;i<numbers.length;i++) {
			
			if(large<numbers[i]) {
				large=numbers[i];
			}
			
		}
		
		return large;
		
		
	}

}
