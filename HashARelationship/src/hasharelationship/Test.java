package hasharelationship;

public class Test {
	
	public static void main(String[] args) {
		 
		Professor professor = new Professor();
		professor.setName("hi");
		professor.setSubject(" java");
		professor.setExperience(100);
		 
		Department department = new Department();
		department.setName(" efgh ");
		department.setcountOfStudents(100);
		department.setProfessor(professor);
		
		Department department2 = new Department();
		department2.setName(" hfdd ");
		department2.setcountOfStudents(100);
		department2.setProfessor(new Professor("WEY", "SQL", 100));
		
		Department department3 = new Department("hi",100, new Professor("sff","sql", 100));	
		
		System.out.println(department);
		System.out.println(department2);
		System.out.println(department3);
		
		
	}

}
