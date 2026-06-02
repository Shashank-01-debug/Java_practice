package com.cal;

public class MethodOverloadingDemo {

	public static void main(String[] args) {
		
		int a=10;
		int  b=5;
		int  c=20;
		double d=25;
				
 System.out.println(calculateSum(a,b));
 System.out.println(calculateSum(a,c));
  calculateSum(a, b, c);
  System.out.println(calculateSum(a,d));

	}
	
	
	private static int calculateSum(int a,int b) {
		return a+b;
	}
	
	private static int calculateSum(int a, int b, int c) {
		
		return a+b+c;
	}
	
	private static double calculateSum(int a, double d) {
		
		return a+d;
		
	}

}
