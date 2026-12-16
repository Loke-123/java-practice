package collections;

import java.util.HashSet;
import java.util.Objects;
import java.util.Set;


public class HashSetOperations {
	
	public static void main(String[] args) {
		
		Set<Students> stn = new HashSet<Students>();
		
		Students stn1 = new Students(1,"Hi");
		Students stn2 = new Students(2,"Bye");
		Students stn3 = new Students(3,"Bye");
	
		System.out.println(stn2.hashCode());
		System.out.println(stn3.hashCode());
		
		stn.add(stn1);
		stn.add(stn2);
		stn.add(stn3);
		
		System.out.println(stn);
	}	

	}
	class Students{
		int id;
		String name;
		public Students() {
			super();
			
		}
		public Students(int id, String name) {
			super();
			this.id = id;
			this.name = name;
		}
		public int getId() {
			return id;
		}
		public void setId(int id) {
			this.id = id;
		}
		public String getName() {
			return name;
		}
		public void setName(String name) {
			this.name = name;
		}
		@Override
		public String toString() {
			return "Students [id=" + id + ", name=" + name + "]";
		}
		@Override
		public int hashCode() {
			return Objects.hash(Integer.valueOf(id), name);
		}
		@Override
		public boolean equals(Object obj) {
			if (this == obj)
				return true;
			if (obj == null)
				return false;
			if (getClass() != obj.getClass())
				return false;
			Students other = (Students) obj;
			return id == other.id && Objects.equals(name, other.name);
		}
		
		
	}


