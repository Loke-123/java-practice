package mapoperations;

public class Calculator {
	
	public static void main(String[] args) {
		
		 Calculator cal =new Calculator();
		 cal.sum(10, 20);
		 cal.sum(10,20,40);
		 cal.sum(20,40,60,80);
		 cal.sum();
	}
		 //variable arguments
		 public void sum(Integer...in) {
		 int sum =0;
		 for(int a : in) {
			 sum+= a;
		 }
		System.out.println(sum);
}

}
