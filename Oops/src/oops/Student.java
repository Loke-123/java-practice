package oops;

public class Student {
	
	int id;
	String name;
	String branch;
	String address;
	float height;
	
	Student(){
		System.out.println(" Student details...........");
		
	}
	Student(int newId, String newName, String newBranch,String newAddress, float newHeight){
		id = newId;
		name = newName;
		branch = newBranch;
		address = newAddress;
		height = newHeight;
		
	}
	
	
	
	void id() {
		id+= 10;
		
	}
	void height() {
	      height +=4;
	}
	
		
	}

