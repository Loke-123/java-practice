package abstraction;

public class Lion extends Animal{

	@Override
	public void sound() {
		System.out.println(" Roar..........");
		
	}
	@Override
	public void sleeping() {
		System.out.println(" Lion is SLeeping...");
	
	}
	@Override
	public int noOfLegs() {
		return 4;
	}

}
