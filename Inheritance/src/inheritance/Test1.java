package inheritance;

public class Test1 {
	public static void main(String[] args) {
		 Tiger  t = new  Tiger();
		 t.walking();
		 t.running();
		 
		 Cat c = new Cat(10,"white");
		 System.out.println(c.age);
		 System.out.println(c.colour);
		
		 c.print();
		 c.sleep();
		 c.running();
		 c.walking();
		
	}

}
