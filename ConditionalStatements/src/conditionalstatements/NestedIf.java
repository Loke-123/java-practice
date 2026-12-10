package conditionalstatements;

import java.util.Scanner;

public class NestedIf {

	public static void main(String[] args) {
		 Scanner sc = new Scanner(System.in);
		  System.out.println(" Enter a age :");
		  
		   int age = sc.nextInt();
		   System.out.println(" Do you have liscense :");
		   
		   boolean hisLiscense = sc.nextBoolean();
		   
		   if(age >= 18) {
			if(hisLiscense) {
			   System.out.println(" you can drive ");
		   }else {
			   System.out.println(" Applt for liscense");
		   }
		   }else {
				System.out.println(" you are minor can not drive ");
		   
		   sc.close(); 
	} 
	}
	}
