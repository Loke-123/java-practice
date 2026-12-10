package conditionalstatements;

import java.util.Scanner;

public class CalculatorApplication {
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		int num1 = 5;
		int num2 = 10;
		
		System.out.println(" 1. Addition ");
		System.out.println(" 2. Subtraction ");
		System.out.println(" 3. Multiplication ");
		System.out.println(" 4. Devision ");
		System.out.println(" 5. Module ");
		
		System.out.println(" Enter an option ");
		
		int numbers = sc.nextInt();
		
		switch(numbers) {
		case 1:
			System.out.println(" Addition is : " + (num1 + num2));
			break;
		case 2:
			System.out.println(" Subtraction is : " + (num1 - num2));
			break;
		case 3:
			System.out.println(" Multiplication is : " + (num1 * num2));
			break;
		case 4:
			System.out.println(" Devision is : " + (num1 / num2));
			break;
		case 5:
			System.out.println(" Module is : " + (num1 % num2));
			break;
		default:
			System.out.println(" Invalid Option ");
			
		}
		sc.close();
		
	}

}
