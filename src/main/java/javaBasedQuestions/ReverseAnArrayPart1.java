package javaBasedQuestions;

public class ReverseAnArrayPart1 {

	public static void main(String[] args) {
		
		
		int[] input = {10,20,30,40};
		int[] resultArray = new int[input.length];
		int index=0;
		
		for(int i=input.length-1;i>=0;i--) {
			resultArray[index]=input[i];
			index++;
			
		}
		for(int num:resultArray) {
			System.out.println(num);
		}

	}

}
