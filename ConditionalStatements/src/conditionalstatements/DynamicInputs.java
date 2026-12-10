package conditionalstatements;

import java.util.Scanner;

public class DynamicInputs {
	
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		 
		System.out.println("Enter a Marks : ");
		
		int marks = sc.nextInt();
		
		String grade = ((marks > 90) && (marks <= 100)) ? "GradeA"
				   : ((marks > 70) && (marks <= 90)) ? "GradeB"
				   : ((marks > 50) && (marks <= 70)) ? "GradeC"
			       : ((marks > 0) && (marks <= 50))  ? "Fail"
			       : "Invalid Marks";
		System.out.println(marks + " marks : " + grade);
		sc.nextLine();
		
		System.out.println(" Enter a Name : ");
		
		String name = sc.nextLine(); // will accept spaces
		System.out.println(name);
		
		System.out.println(" Enter a Name2 : ");
		String name2 = sc.next();  // will not accept spaces
		System.out.println(name2);
		sc.close();
		
			
	}

}
