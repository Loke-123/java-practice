package exceptionhandling;

import java.util.Scanner;

public class Calculator {
	
	 public static void main(String[] args) {
		 Scanner sc = new Scanner(System.in);
		 System.out.println(" Enter a number1 ");
		  int num1 = sc.nextInt();
		  System.out.println(" enter a number 2 ");
		  int num2 = sc.nextInt();
		  int num3 = 0;
		  try {
			  num3 = num1/num2;
		  }
		  catch(Exception e) {
			 System.out.println(" Divided by zero is not possible..........");
		  }
		  System.out.println(" After division is :"+ num3);
		  sc.close();
	}
	 

}
