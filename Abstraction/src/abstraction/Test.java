package abstraction;

public class Test {
	public static void main(String[] args) {
		 Lion lion  = new Lion();
		 lion.sound();
		 lion.sleeping();
		 lion.noOfLegs();
		 
		 Dog dog = new Dog();
		 dog.sound();
		 dog.sleeping();
		 dog.noOfLegs();
		  
		 Car car = new Car();
		 car.start();
		 System.out.println(Vechile.price);
		 
		 Airtal airtal =new Airtal();
		 airtal.calling();
		 airtal.data();
		 airtal.messaging();
		 airtal.recharging();
		 
		 
		 Jio jio =new Jio();
		 jio.calling();
		 jio.data();
		 jio.messaging();
		 jio.recharging();
		 
	}

}
