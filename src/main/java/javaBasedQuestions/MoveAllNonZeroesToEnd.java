package javaBasedQuestions;

public class MoveAllNonZeroesToEnd {

	public static void main(String[] args) {

		int[] input = { 0, 1, 0, 2, 0, 5, 0 };
		int nonZeroValue = 0;

		for (int current = 0; current < input.length; current++) {
			if (input[current] != 0) {
				int temp = input[nonZeroValue];
				input[nonZeroValue] = input[current];
				input[current] = temp;

				nonZeroValue++;
			}
		}

		for (int num : input) {
			System.out.println(num + " ");
		}

	}

}
