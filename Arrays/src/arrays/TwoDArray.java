package arrays;

import java.util.Arrays;


public class TwoDArray {
	
	public static void main(String[] args) {

		 
		int[][] arr = new int[5][5];
		
		 arr[0][0] = 10;
		 arr[0][1] = 15;
		 arr[0][2] = 20;
		 arr[0][3] = 25;
		 arr[0][4] = 30;
		 arr[1][0] = 20;
		 arr[1][1] = 25;
		 arr[1][2] = 30;
		 arr[1][3] = 35;
		 arr[1][4] = 40;
		 arr[2][0] = 11;
		 arr[2][1] = 22;
		 arr[2][2] = 44;
		 arr[2][3] = 66;
		 arr[2][4] = 78;
		 arr[3][0] = 12;
		 arr[3][1] = 42;
		 arr[3][2] = 79;
		 arr[3][3] = 81;
		 arr[3][4] = 54;
		 arr[4][0] = 95;
		 arr[4][1] = 31;
		 arr[4][2] = 98;
		 arr[4][3] = 25;
		 arr[4][4] = 49;
		 
		 for(int i= 0; i < arr.length; i++) {
			 for(int j=0; j < arr[i].length; j++) {
				 System.out.println(arr[i][j]);
			 }
		 }
				 for(int[] a : arr) {
					 System.out.println(Arrays.toString(a));
				 }
		 }	
				
	
		
	}

