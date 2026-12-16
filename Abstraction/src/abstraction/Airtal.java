package abstraction;

public class Airtal implements Trai{

	@Override
	public void calling() {
		System.out.println("call 1p/1s");
		
	}

	@Override
	public void data() {
		System.out.println(" 2GB ");
		
	}

	@Override
	public void messaging() {
		System.out.println(" 100 SMS..");
		
	}

	@Override
	public void recharging() {
		System.out.println(" call free");
		
	}

}
