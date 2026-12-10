package loop;

import java.util.Scanner;

public class PrimeNumber {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println(" Enter a Number: ");
		
		int num = sc.nextInt();
		int count = 0;
		for(int i= 1; i<=num; i++) {
			if(num % i == 0) {
				count++;
			}
			
			}
		
		    if(count == 2) {
			System.out.print(" This prime number: ");
		    }
			else{
				System.out.print(" this is not a prime number: ");
			}
		    sc.close();
		
		}
		
}
