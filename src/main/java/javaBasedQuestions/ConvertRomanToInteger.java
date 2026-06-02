package javaBasedQuestions;

import java.util.HashMap;

public class ConvertRomanToInteger {

	public static void main(String[] args) {

		String romanNumber = "XIV";
		int previous = 0;
		int result = 0;
		
		HashMap<Character,Integer> romanMap = new HashMap<>();
		
		romanMap.put('I', 1);
		romanMap.put('V', 5);
		romanMap.put('X', 10);
		
		for(int i=romanNumber.length()-1;i>=0;i--) 
		{
			char currentChar = romanNumber.charAt(i);
		    int currentValue = romanMap.get(currentChar);
		    
		    if(currentValue>=previous) {
		    	result= result+currentValue;
		    }
		    
		    else {
		    	result= result-currentValue;
		    }
		    
		    previous=currentValue;
		    //updation of current value to previous value.
			
		}
		
		System.out.println(result);

	}

}
