package encapsulation;

public class Test {
	
	public static void main(String[] args) {
		User user = new User();
		user.setAge(24);
		user.setName("Welcome to java");
		System.out.println(user.getAge());
		System.out.println(user.getName());
	}

}
