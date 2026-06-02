package stack_DS;

import java.util.Stack;

public class ValidParenthesis {

	public static void main(String[] args) {                   

		String input = "())";
		checkParanthesis(input);
		System.out.println(checkParanthesis(input));

	}   //(()

	private static boolean checkParanthesis(String input) {

		char[] characters = input.toCharArray();

		Stack<Character> stack = new Stack<>();

		for (char current : characters) {
			if (current == '(') {
				stack.push(current);
			}

			else {
				if (current == ')') {
					if (stack.isEmpty()) {
						return false;//mismatched occured i.e. no opening bracket present
					}
					
													
					else {
					char topChar = stack.pop();
					if(topChar!='(') {
						return false;
					}
					
					
					}
				}
			}

		}
		
		return stack.isEmpty();
		

	}
}