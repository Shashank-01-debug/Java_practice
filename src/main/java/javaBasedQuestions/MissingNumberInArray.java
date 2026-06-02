package javaBasedQuestions;

public class MissingNumberInArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int[] a = {1,2,4,5,6};
		int missingNum;
		int actualSum = 0;
		int totalSum = 0;
		int n=6;
		
		for(int i=1;i<=n;i++) {
			totalSum+=i;
		}
		
		
		
		for(int x:a) {
			
			actualSum+=x;
		}
		
		
		missingNum=totalSum-actualSum;
		System.out.println(missingNum);

	}

}
