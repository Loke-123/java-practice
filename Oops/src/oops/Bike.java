package oops;

public class Bike {
	
	String colour;
	int gear;
	int speed;
	double petrolCapacity;
	
	Bike(){
	}
	Bike(String newColour){
		colour = newColour;
	}
	
	void increaseGear() {
		gear++;
	}
	void accelerator() {
		speed +=20;
	}
	void brake(){
		gear--;
		speed -=10;
		
	}

}
