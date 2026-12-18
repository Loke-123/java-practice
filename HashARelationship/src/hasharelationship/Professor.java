package hasharelationship;

public class Professor {
	
	private String name;
	private String subject;
	private int experience;
	
	public Professor() {
		
	}
	
	public Professor(String name, String subject, int experience) {
		this.name = name;
		this.subject = subject;
		this.experience = experience;
	}
	
	public void setName(String name) {
		this.name = name;
	}
	
	public String getName() {
		return name;
	}
	
	public void setSubject(String subject) {
		this.subject = subject;
	}
	
	public String getSubject() {
		return subject;
	}
	public void setExperience(int experience) {
		this.experience = experience;
	}
	
	public int getExperience() {
		return experience;
	}
	
	@Override
	public String toString() {
		return "Professor[name=" + name + ", subject=" + subject + ", experience=" + experience+"]";
	}
	

}
