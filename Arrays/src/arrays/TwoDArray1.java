package arrays;

import java.util.Arrays;
import java.util.Scanner;

public class TwoDArray1 {
	
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		int[][] arr = new int[5][5];
		for(int i=0; i<arr.length; i++) {
			for(int j=0; j<arr[i].length; j++) {
				System.out.println(" Enter a values ["+ i +"]["+ j +"]:");
				arr[i][j]=sc.nextInt();
			}
		
	}
		System.out.println(" Array Elements: ");
		for(int i=0; i < arr.length; i++) {
			for(int j=0; j < arr[i].length; j++) {
				System.out.println(arr[i][j]);
				
			}
		}
		System.out.println(" 2D Array Elements :");
		for(int[] a : arr) {
			System.out.println(Arrays.toString(a));
				
			}
		sc.close();
		}
	
	}


