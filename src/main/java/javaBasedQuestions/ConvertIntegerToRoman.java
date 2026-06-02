package javaBasedQuestions;

public class ConvertIntegerToRoman {

	public static void main(String[] args) {

		int num=25;
		
		String[] symbols = {"L","X","V","I"};
		int[] value = {50,10,5,1};
		
		StringBuilder sb = new StringBuilder();
		
		for(int i=0;i<value.length;i++) {
			while(num>=value[i]) {
				num= num-value[i];
				sb.append(symbols[i]);
			}
		}
		
		
		System.out.println(sb.toString());
		
		}

	}


