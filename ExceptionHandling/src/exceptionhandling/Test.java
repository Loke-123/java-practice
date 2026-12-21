package exceptionhandling;

import java.util.Scanner;

public class Test {
	
	public static void main(String[] args) {
		Scanner sc;
		try {
			System.out.println(" Enter a age ");
			 sc = new Scanner(System.in);
			 int age = sc.nextInt();
			 if(age > 18) {
				 System.out.println(" you can vote");
			 }
			 else {
				 throw new InvalidAgeException(" You are eligible for vote");
			 }
		}
		catch(InvalidAgeException e) {
			System.out.println(e);
		}
		
	}

}
