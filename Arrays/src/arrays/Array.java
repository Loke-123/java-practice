package arrays;

import java.util.Scanner;

public class Array {
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println(" Enter a student ");
	      int size=sc.nextInt();
		  double[] marks = new double[size];
		  for(int i=0; i<marks.length;i++){
			  System.out.println("marks for student:" + (i+1));
			  marks[i]=sc.nextDouble();
			  
		  }
		  for(int i=0; i<marks.length;i++){
			  System.out.println("marks for student:" + (i+1)+ " " + marks[i]);
			  
		  }
		  
		  sc.close();
		  
		  
		
	}

	}


