package com.cal;

import java.util.Arrays;

public class JaggedArrayDemo {

	public static void main(String[] args) {
		
		int j[][] = new int[3][];
		j[0]= new int[] {10,29,37};
		j[1] = new int[] {50,80};
		j[2] = new int[] {500};
		
		int rowLength= j.length;
		for (int rowIndex = 0; rowIndex < rowLength; rowIndex++) {
			
			for(int colIndex=0; colIndex<j[rowIndex].length; colIndex++) {
				
				System.out.print(j[rowIndex][colIndex]+" ");
				
			}
			System.out.println();
		}
	}

}
