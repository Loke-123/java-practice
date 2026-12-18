package hasharelationship;

public class Department {
	
	 private String name;
	 
	  int countOfStudents;
	    private Professor professor;
	    
	    public Department() {
	    	
	    }
	    public Department(String name, int countOfStudents, Professor professor ) {
	    	this.name = name;
	    	this.countOfStudents= countOfStudents;
	    	this.professor= professor;
	    }
	    
	    public void setName(String name) {
	    	this.name= name;
	    }
	    
	    public String getName() {
	    	return name;
	    }
	  
	    public void setcountOfStudents(int countOfStudents) {
	    	this.countOfStudents= countOfStudents;
	    }
	    
	    public int getcountOfStudents() {
	    	return countOfStudents;
	    }
	    public void setProfessor(Professor professor) {
	    	this.professor= professor;
	    }
	    
	    public Professor getProfessor() {
	    	return professor;
	    }
	    
	    @Override
	     public String toString() {
	    	return "Department(name="+ name+ ", countOfStudents="+ countOfStudents+", professor="+ professor +"]"; 
	    }

}
