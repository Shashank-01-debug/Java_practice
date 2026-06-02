package stack_DS;

import java.util.Stack;

public class Stack_101 {

	public static void main(String[] args) {

		Stack<String> stack = new Stack<>();
		stack.push("java");
		stack.push("book");
		stack.push("mouse");

		System.out.println(stack);

		stack.pop();
		System.out.println("after using pop method: " + stack);
		System.out.println(stack.peek());
		System.out.println(stack.isEmpty());
		int javaPosition = stack.search("java");
		System.out.println(javaPosition);
		

	}

}
