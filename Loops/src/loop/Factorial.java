package loop;

import java.util.Scanner;

public class Factorial{
	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		System.out.println(" Enter a Number: ");
		int num = sc.nextInt();
		int value = 1;
		for(int i=1; i<=num; i++) {
			value*=i;
		}
		System.out.println(value);
		sc.close();
	}
}
