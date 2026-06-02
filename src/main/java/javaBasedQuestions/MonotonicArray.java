package javaBasedQuestions;

public class MonotonicArray {

	public static void main(String[] args) {
		
		int[] a= {1,2,5,3,4};
		boolean decreasing = true;
		boolean increasing = true;
		
		for(int i=1;i<a.length;i++) {
			if(a[i-1]<a[i]) {
				decreasing=false;
				
			}
			
			else if(a[i-1]>a[i]) {
				increasing= false;
			}
		}
		
	if(increasing||decreasing==true) {
		
		System.out.println("Array is monotonic in nature");
		
	
	}
	else {
		System.out.println("Non monotonic array");
	}

	}

}
