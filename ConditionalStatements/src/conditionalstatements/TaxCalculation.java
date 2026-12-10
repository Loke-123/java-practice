package conditionalstatements;

import java.util.Scanner;

public class TaxCalculation {
	
	public static void main(String[] args) {
		
		Scanner sc = new Scanner (System.in);
		 
		System.out.println(" Enter a salary : ");
		
		 double salary = sc.nextDouble();
		  if(salary > 0 && salary < 25000) {
			  System.out.println(" No tax for you ");
			  
		  }else if(salary >= 25000 && salary < 50000){
			  double tax = (5 * salary) / 100;
			  System.out.println(" tax for your salary is : " + tax);
			  
		  }else if(salary >= 50000 && salary < 100000){
			  double tax = (20 * salary) / 100;
			  System.out.println(" tax for your salary is : " + tax);
			  
		  }else if(salary >= 100000){
			  double tax = (30 * salary) / 100;
			  System.out.println(" tax for your salary is : " + tax);
		  }
		  else
		  {
			  System.out.println(" Enter a salary is positive ");
		  }
		
		sc.close();
	}

}
