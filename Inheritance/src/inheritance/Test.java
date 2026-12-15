package inheritance;

public class Test {
	
	public static void main(String[] args) {
		
		Parent p = new Parent();
		System.out.println(p.a);
		p.m1();
		
		Child ch = new Child();
		System.out.println(ch.b);
		ch.m2();
		p.m1();
		
		System.out.println(ch.a);
		System.out.println(p.a);
	}
	
}