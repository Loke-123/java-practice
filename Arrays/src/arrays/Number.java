package arrays;

public class Number {
	public static void main(String[] args) {
		 int[] arr = {0,1,2,3,4,5,5,6,7,8};
		 int target = 6;
		 int res = -1;
		 for(int i = 0; i< arr.length; i++) {
			 if(arr[i] == target) {
				 res = i;
				 break;
			 }
		 }
		if(res == -1) {
			System.out.println(" Found ");
		}
		else {
			System.out.println(" Not at index :"+ res);
		}
	} 
	
	}

