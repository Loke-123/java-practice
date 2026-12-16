package inheritance;

public class Test2 {
	
	public static void main(String[] args) {
		
		VI vi = new VI();
		long number = vi.number();
		System.out.println("number "+ number);
		
		Uniour uniour = new Uniour();
		long number2= uniour.number();
		System.out.println(" number2 :"+ number2);
		  
		//parent reference variable holding a child class object
		
		
		Sim sim = new VI();
		System.out.println(sim.number());
		
		
		
		
	}
}