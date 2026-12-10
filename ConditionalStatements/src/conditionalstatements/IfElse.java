package conditionalstatements;

import java.util.Scanner;

public class IfElse {

	
	public static void main(String[] args) {
		
		Scanner sc = new  Scanner(System.in);
		
		System.out.println("Enter Number:");
		 
		int num = sc.nextInt();
		
		if(num == 0) {
		   System.out.println("Zero");
		}
		if(num % 2 == 0) {
			System.out.println("Even Number");
		}else {
			System.out.println("Odd Number");
		}
		sc.close();
	}
}
