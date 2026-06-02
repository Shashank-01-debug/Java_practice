package twoPointerApproachQuestion;

public class DesiredSumUsingTwoPointerApproach {

	public static void main(String[] args) {

		int[] arr = {2,11,7,15};
		int target =9;
		boolean flag=false;
		
		int leftPointer=0;
		int rightPointer=arr.length-1;
		
		while(leftPointer<rightPointer) {
			
			int sum=arr[leftPointer]+arr[rightPointer];
			if(sum==target) {
				
				System.out.println("Pair Found: "+arr[leftPointer]+"and"+arr[rightPointer]);
				flag=true;
				 break;
				
			}
			else if(sum<target) {
				leftPointer++;
				
			}
			else {
				rightPointer--;
			}
			
			
			
		}
		if(!flag) {
			System.out.println("No pair Found");
		}

	}

}
