package inheritance;

public class Cat extends Tiger {
	int age = 5;
	String colour = "black";
	void sleep() {
		System.out.println(" cat is sleeping ");
	}
	
	void print() {
		System.out.println(this.colour);
		System.out.println(super.colour);
		 System.out.println(this.age);
	}
	Cat(String colour){
		this.colour=colour;
	}
	Cat(int age){
		this("black");
		this.age = age;
		
	}
	Cat(int age, String colour){
		this.age = age;
		this.colour= colour;
	}
	
		
	}

