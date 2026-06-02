package com.cal;

public class TwoDArrayDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int b[][] = new int[2][2];

		b[0][0] = 10;
		b[0][1] = 20;
		b[1][0] = 30;
		b[1][1] = 40;
		
		int rowLength = b.length;
		int colLength = b[0].length;

		for (int rowIndex = 0; rowIndex<rowLength; rowIndex++) {

			for (int colIndex = 0; colIndex < colLength; colIndex++) {
				 System.out.print(b[rowIndex][colIndex]+" ");
			}

			System.out.println();

		}
	}

}
