package abstraction;

public class Dog extends Animal {

	@Override
	public void sound() {
	System.out.println(" BOW BOW.........");
		
	}
	@Override
	public void sleeping() {
	System.out.println("sleeping............");
		
	}
	@Override
	public int noOfLegs() {
		return 4;
	}
	

}
