package javaBasedQuestions;

public class SumOfArray {
	static int sum;
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int[] nums = {1,24,33,44};
	
	
	for(int i=0;i<=nums.length-1;i++) {
		
		//sum+=nums[i];
		
	}
	

	//System.out.println(sum);
	
	
	for(int temp:nums) {
		
		try {
			sum+=temp;
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
	
	System.out.println(sum);
	
	}

}
