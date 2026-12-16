package filehandling;
import java.io.File;
public class FileExample {
	public static void main(String[] args) {
		
		 File file = new File("example.txt");
		 if(file.exists()) {
			 System.out.println(" File is exists");
		 }
		 else {
			 System.out.println(" File is does not exist ");
		 }
		
	}

}
