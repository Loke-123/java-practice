package conditionalstatements;

import java.util.Scanner;

public class SmallestNumber {
	
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println(" Enter a Number 1 ");
		int num1 = sc.nextInt();
		System.out.println(" Enter a Number 2 ");
		int num2 = sc.nextInt();
		System.out.println(" Enter a Number 3 ");
		int num3 = sc.nextInt();
	
		if(num1 <= num2 && num2 <= num3 ) {
			System.out.println(" Smallest Number : " + num1);
		}
		else if(num2 <= num1 && num2 <= num3) {
			System.out.println(" Smallest Number : " + num2);
		}
		else{
			System.out.println(" Smallest Number : " + num3);
		}
		sc.close();
	}

}
