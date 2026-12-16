package arrays;
import java.util.Arrays;
public class Company {
	 
	String name;
	 Employee[] employess;
	 
	 public static void main(String[] args) {
		
		  Employee emp1 = new Employee(1, "naga", 4647);
		  Employee emp2 = new Employee(2, "pooja",8986);
		  Employee emp3 = new Employee(3, "sri", 35654);
		  
		  Employee[] emps = new Employee[3];
		  emps[0] = emp1;
		  emps[1] = emp2;
		  emps[2] = emp3;
		  
		  Company company = new Company();
		  company.name = "FLMEDUTECH";
		  company.employess=emps;
		  System.out.println(company);
	}

	 @Override
	 public String toString() {
		return "Company [name=" + name + ", employess=" + Arrays.toString(employess) + "]";
			
	 }
	 
	 
}
