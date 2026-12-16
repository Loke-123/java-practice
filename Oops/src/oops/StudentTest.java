package oops;

public class StudentTest {

	public static void main(String[] args) {
		
		Student mystu = new Student(6,"Hello","ece","mup",4.5f);
		System.out.println(mystu.id+ " " +mystu.name+ " " +mystu.branch+ " " +mystu.address+ " " +mystu.height);
		
		
		
		Student s1 = new Student();
		
		s1.id =1;
		s1.name="Priya";
		s1.branch="Mca";
		s1.address="Iru";
		s1.height=5.2f;
		
		System.out.println(" Student Id: "+s1.id);
		System.out.println(" Student Name: "+s1.name);
		System.out.println(" Student Branch: "+s1.branch);
		System.out.println(" Student Address: "+s1.address);
		System.out.println(" Student Height: "+s1.height);
		
		
        Student s2 = new Student();
		
		s2.id =2;
		s2.name="Siri";
		s2.branch="Mba";
		s2.address="Sap";
		s2.height=5.3f;
		
		System.out.println(" Student Id: "+s2.id);
		System.out.println(" Student Name: "+s2.name);
		System.out.println(" Student Branch: "+s2.branch);
		System.out.println(" Student Address: "+s2.address);
		System.out.println(" Student Height: "+s2.height);
		
        Student s3 = new Student();
		
		s3.id =3;
		s3.name="Naga";
		s3.branch="Mca";
		s3.address="Nrt";
		s3.height=5.5f;
		
		System.out.println(" Student Id: "+s3.id);
		System.out.println(" Student Name: "+s3.name);
		System.out.println(" Student Branch: "+s3.branch);
		System.out.println(" Student Address: "+s3.address);
		System.out.println(" Student Height: "+s3.height);
		
        Student s4 = new Student();
		
		s4.id =4;
		s4.name=" Vaishu";
		s4.branch="Mca";
		s4.address="Cpt";
		s4.height=5.3f;
		
		System.out.println(" Student Id: "+s4.id);
		System.out.println(" Student Name: "+s4.name);
		System.out.println(" Student Branch: "+s4.branch);
		System.out.println(" Student Address: "+s4.address);
		System.out.println(" Student Height: "+s4.height);
		
        Student s5 = new Student();
		
		s5.id =5;
		s5.name="Neelu";
		s5.branch="Mca";
		s5.address="Cpt";
		s5.height=5.0f;
		
		System.out.println(" Student Id: "+s5.id);
		System.out.println(" Student Name: "+s5.name);
		System.out.println(" Student Branch: "+s5.branch);
		System.out.println(" Student Address: "+s5.address);
		System.out.println(" Student Height: "+s5.height);
		
		s1.id();
		System.out.println(" Student Id: "+ s1.id);
		s1.id();
		System.out.println(" Student Id: "+ s1.id);
		s1.height();
		System.out.println(" Student Height: "+s1.height);
		
		s2.id();
		System.out.println(" Student Id: "+ s2.id);
		s2.id();
		System.out.println(" Student Id: "+ s2.id);
		s2.height();
		System.out.println(" Student Height: "+s2.height);
		
		s3.id();
		System.out.println(" Student Id: "+ s3.id);
		s3.id();
		System.out.println(" Student Id: "+ s3.id);
		s3.height();
		System.out.println(" Student Height: "+s3.height);

		s4.id();
		System.out.println(" Student Id: "+ s4.id);
		s4.id();
		System.out.println(" Student Id: "+ s4.id);
		s4.height();
		System.out.println(" Student Height: "+s4.height);
		
		s5.id();
		System.out.println(" Student Id: "+ s5.id);
		s5.id();
		System.out.println(" Student Id: "+ s5.id);
		s5.height();
		System.out.println(" Student Height: "+s5.height);
		
		
	}
}
