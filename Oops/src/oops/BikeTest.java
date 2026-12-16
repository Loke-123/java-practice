package oops;

public class BikeTest {
	
	public static void main(String[] args) {
		Bike myBike = new Bike();
			
			myBike.colour="blue";
			myBike.gear=2;
			myBike.speed=2;
			myBike.petrolCapacity=5;
			Bike secondBike = new Bike("pink");
			System.out.println(secondBike.colour);
			 
		System.out.println("myBike colour:" + myBike.colour);
		System.out.println("myBike gear:" + myBike.gear);
		System.out.println("myBike speed:" + myBike.speed);
		System.out.println("myBike petrolCapacity:" + myBike.petrolCapacity);
			
	myBike.increaseGear();
	System.out.println("myBike gear:" + myBike.gear);
	myBike.increaseGear();
	System.out.println("myBike gear:" + myBike.gear);
	myBike.accelerator();
	System.out.println("myBike speed:" + myBike.speed);
	myBike.accelerator();
	System.out.println("myBike speed:" + myBike.speed);
	myBike.brake();
	System.out.println("myBike gear:" + myBike.gear);
	System.out.println("myBike speed:" + myBike.speed);
	
		
	}
		
	}


