package filehandling;
	import java.io.File;
	import java.io.FileInputStream;
	import java.io.FileNotFoundException;
	import java.io.FileOutputStream;
	import java.io.IOException;

	public class ByteStream {

	    public static void main(String[] args) {

	        ByteStream byteStream = new ByteStream();

	        byteStream.writeIntoFile();
	        byteStream.ReadIntoFile();
	    }

	    public void ReadIntoFile() {

	        File file = new File("E:\\HTML\\hi.txt");
	        FileInputStream fis = null;

	        try {
	            fis = new FileInputStream(file);

	            int temp;

	            while ((temp = fis.read()) != -1) {
	                System.out.print((char) temp);
	            }
	        }
	        catch (FileNotFoundException e) {
	            System.out.println(e);
	        }
	        catch (IOException e) {
	            System.out.println(e);
	        }
	        finally {
	            try {
	                if (fis != null) {
	                    fis.close();
	                }
	            }
	            catch (IOException e) {
	                System.out.println(e);
	            }
	        }
	    }

	    public void writeIntoFile() {

	        File file = new File("E:\\HTML\\hi.txt");
	        File file2 = new File("E:\\HTML\\output.txt");

	        FileInputStream fis = null;
	        FileOutputStream fos = null;

	        try {
	            fis = new FileInputStream(file);
	            fos = new FileOutputStream(file2);

	            int temp;

	            while ((temp = fis.read()) != -1) {
	                fos.write(temp);
	            }

	            System.out.println("File copied successfully!");
	        }
	        catch (FileNotFoundException e) {
	            System.out.println(e);
	        }
	        catch (IOException e) {
	            System.out.println(e);
	        }
	        finally {
	            try {
	                if (fis != null) {
	                    fis.close();
	                }

	                if (fos != null) {
	                    fos.close();
	                }
	            }
	            catch (IOException e) {
	                System.out.println(e);
	            }
	        }
	    }
	} 