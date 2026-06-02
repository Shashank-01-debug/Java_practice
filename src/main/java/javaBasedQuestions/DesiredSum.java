package javaBasedQuestions;

public class DesiredSum {

	public static void main(String[] args) {
		
		 int[] arr = {2, 7, 11, 15};
	        int target = 18;
	        
	        boolean flag= false;
	        
	        for(int i=0;i<arr.length;i++) {
	        	
	        	for(int j=0;j<arr.length;j++) {
	        		
	        		if(arr[i]+arr[j]==target) {
	        			System.out.println("pair found on index:"+i+" and "+j);
	        			flag =true;
	        			break;
	        		}
	        		
	        		
	        	}
	        	
	        	if(flag) {
	        		break;
	        	}
	        }
	        
	        if(!flag) {
	        	
	        	System.out.println("No pair found");
	        }
		

	}

}
