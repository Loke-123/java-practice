package arrays;

import java.util.Scanner;

 public class AllDataTypesArrays {
	 
  public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		//1.byte
		System.out.println(" enter bytearray size: ");
		int n1= sc.nextInt();
		 byte[] bytearr = new byte[n1];
		 System.out.println(" enter a byte value: ");
		 for(int i=0; i<n1;i++) {
			 bytearr[i]=sc.nextByte();
		 }
		 System.out.println(" byte array: ");
		 for(int i=0; i<n1;i++) {
			System.out.println(bytearr[i]);
		 }
		 //2.short
		    System.out.println(" enter shortarray size: ");
			int n2= sc.nextInt();
			 short[] shortarr = new short[n2];
			 System.out.println(" enter a short value: ");
			 for(int i=0; i<n2;i++) {
				 shortarr[i]=sc.nextShort();
			 }
			 System.out.println(" short array: ");
			 for(int i=0; i<n2;i++) {
				System.out.println(shortarr[i]);
			 }
			 //3.int
		    System.out.println(" enter int array size: ");
				int n3= sc.nextInt();
				 int[] intarr = new int[n3];
				 System.out.println(" enter a int value: ");
				 for(int i=0; i<n3;i++) {
					 intarr[i]=sc.nextInt();
				 }
				 System.out.println(" int array: ");
				 for(int i=0; i<n3;i++) {
					System.out.println(intarr[i]);
				 }
				 //4.long
				 System.out.println(" enter longarray size: ");
					int n4= sc.nextInt();
					 long[] longarr = new long[n4];
					 System.out.println(" enter a long value: ");
					 for(int i=0; i<n4;i++) {
						 longarr[i]=sc.nextLong();
					 }
					 System.out.println(" long array: ");
					 for(int i=0; i<n4;i++) {
						System.out.println(longarr[i]);
					 }
					 //5.float
					 System.out.println(" enter floatarray size: ");
						int n5= sc.nextInt();
						 float[] floatarr = new float[n5];
						 System.out.println(" enter a float value: ");
						 for(int i=0; i<n5;i++) {
							 floatarr[i]=sc.nextFloat();
						 }
						 System.out.println(" float array: ");
						 for(int i=0; i<n5;i++) {
							System.out.println(floatarr[i]);
						 }
						 //6.double
						 System.out.println(" enter doublearray size: ");
							int n6= sc.nextInt();
							 double[] doublearr = new double[n6];
							 System.out.println(" enter a double value: ");
							 for(int i=0; i<n6;i++) {
								 doublearr[i]=sc.nextDouble();
							 }
							 System.out.println(" double array: ");
							 for(int i=0; i<n6;i++) {
								System.out.println(doublearr[i]);
							 }
							 //7.char
							 System.out.println(" enter chararray size: ");
								int n7= sc.nextInt();
								 char[] chararr = new char[n7];
								 System.out.println(" enter a char value: ");
								 for(int i=0; i<n7;i++) {
									 chararr[i]=sc.next().charAt(0);
								 }
								 System.out.println(" char array: ");
								 for(int i=0; i<n7;i++) {
									System.out.println(chararr[i]);
								 }
								 //8.boolean
								 System.out.println(" enter booleanarray size: ");
									int n8= sc.nextInt();
									 boolean[] booleanarr = new boolean[n8];
									 System.out.println(" enter a boolean value: ");
									 for(int i=0; i<n8;i++) {
										 booleanarr[i]=sc.nextBoolean();
									 }
									 System.out.println(" boolean array: ");
									 for(int i=0; i<n8;i++) {
										System.out.println(booleanarr[i]);
									 }
									 //9.string
									 System.out.println(" enter stringarray size: ");
										int n9= sc.nextInt();
										 String[] stringarr = new String[n9];
										 System.out.println(" enter a string value: ");
										 for(int i=0; i<n9;i++) {
											 stringarr[i]=sc.next();
										 }
										 System.out.println(" string array: ");
										 for(int i=0; i<n9;i++) {
											System.out.println(stringarr[i]);
										 }
	sc.close();
								 
	}

}
