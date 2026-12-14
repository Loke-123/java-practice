package arrays;

public class BinarySearch {
	
	 public static void main(String[] args) {
		 
		 int arr[] = {2,4,5,6,7,9,10,12,15,17,19,20};
		 int start = 0;
		 int end = arr.length-1;
		 int target = 12;
		 int res =-1;
		 while(start<=end) {
			 int mid = (start+end)/2;
			 if(arr[mid]==target) {
				 res = mid;
				 break; 
			 }
			 else if(arr[mid]< target) {
				 start = mid+1;
			 }
			 else {
				 end = mid-1;
			 }
		 }
			 if(res == -1) {
				 System.out.println("Not Found");
			 }
			 else {
				 System.out.println(" Found and value is:"+ res);
			 }
		 }
		
	}

