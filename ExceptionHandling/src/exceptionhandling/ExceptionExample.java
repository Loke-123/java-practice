package exceptionhandling;

public class ExceptionExample {
	 public static void main(String[] args) {
		
		 try {
			  int a = 15;
			  int b = 0;
			  int result = a/b;
			  System.out.println(" Result is :"+ result);
		 }
		 catch(ArithmeticException e) {
			 System.out.println("Error message can not be divisible by zero....");
			 System.out.println(" Exception Message :"+ e.getMessage());
		 }
		 System.out.println("Program continous..");
	}

}
