package mapoperations;

import java.util.ArrayList;
import java.util.Scanner;

public class WithOutMap {
	public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	ArrayList<Character> list = new ArrayList<Character>();
	for(int i=0; i<10;i++) {
		char c =sc.next().charAt(0);
		list.add(c);
		
	}
	int[] arr = new int[256];
	for(char c:list ) {
		int num = c;
		arr[num]++;
	}
	for(int i =0; i<256;i++) {
		if(arr[i]!=0) {
			System.out.println((char)i + "-"+arr[i]);
		}
	}
	sc.close();
	}

}
