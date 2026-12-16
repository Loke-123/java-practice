package polymorphism;

public class Calculator {
	
	public static void main(String[] args) {
	 
		int sum =Calculator.sum();
		System.out.println(sum);
		sum =Calculator.sum(20,15);
		System.out.println(sum);
		Calculator.sum(20,30,50);
		
	}
	static int sum(){
		int a= 10+15;
		return a;
		
	}
	static int sum(int a, int b) {
		int c= a+b;
		return c;
	}
	static void sum(int a,int b, int c) {
		int d=a+b+c;
		System.out.println(d);
	}

}
