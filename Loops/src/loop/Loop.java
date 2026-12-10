package loop;

import java.util.Scanner;

public class Loop {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
	    // int i =1;
		//for ( i = 1; i <= 20; i++) {
			//System.out.println( i + " Hello java " );
	//	}
		 //int i =100;
		//	for ( i = 100; i >= 20; i++) {
			//	System.out.println( i + " Hello java " );
			//}
		 // i =1;
			//for ( i = 1; i <= 20; i--) {
				//System.out.println( i + " Hello java " );
			//}
		System.out.println(" Enter how many time you want to print.");
		
		int times = sc.nextInt();
		for( int i= 1; i <= times; i++) {
		System.out.println( i + " Times ");
		}

	
		System.out.println(" Enter a number ");
		times =sc.nextInt();
		while( times != 0) {
			System.out.println( times + " Times");
			times = sc.nextInt();
		}
		sc.close();
	}
	
}
