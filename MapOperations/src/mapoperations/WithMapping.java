package mapoperations;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class WithMapping {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		ArrayList<Character> list = new ArrayList<Character>();
		for(int i =0 ;i<10; i++) {
			char c =sc.next().charAt(0);
			list.add(c);
		}
		Map<Character,Integer> map = new HashMap<Character,Integer>();
		for(char ch :list) {
			if(map.containsKey(ch)) {
				int count =map.get(ch);
				map.put(ch, count+1);
				
			}
			else
			{
				map.put(ch, 1);
			}
			for(Character key :map.keySet()) {
				System.out.println(key+ ":"+map.get(key));
			}
		}
		
		
	}

}
