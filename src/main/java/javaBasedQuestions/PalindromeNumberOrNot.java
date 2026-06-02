package javaBasedQuestions;

public class PalindromeNumberOrNot {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int number =12321;
		int copy=number;
		int lastDigit =0;
		int reverse=0;
		
		while(copy>0) {
		
			lastDigit = copy%10;
			reverse=reverse*10+lastDigit;
			copy=copy/10;
			
			
		}
		
		
		if(number==reverse) {
			System.out.println("Number is palindrome in nature "+number);
			
		}
		else {
			System.out.println("Not a palindrome " +number);
		}

	}

}
