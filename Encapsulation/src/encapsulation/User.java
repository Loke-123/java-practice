package encapsulation;

public class User {
	  
	private int age;
	private String name;
	//getters and setters
	public void setAge(int age) {
		if(age>0) {
		this.age = age;
		}
		else {
			System.out.println(" Invalid..........");
		}
	}
	public int getAge() {
		return this.age;
		
	}
	
	public void setName(String name) {
		this.name = name;
	}
	public String getName() {
		return this.name;
	}

}
