package access;

public class Class1 {
	
	public int a =15;
	private int b = 25; 
	protected int c = 50;  
	public void hi() {
		System.out.println(" Welcome to java ");
	}
	public Class1() {
		
	}
	public static void main(String[] args) {
		Class1 obj = new Class1();
		
	
		System.out.println(obj.a);
		System.out.println(obj.b);
		obj.hi();
		
	}
	
}
