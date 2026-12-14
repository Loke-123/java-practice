package collections;

import java.util.HashSet;
import java.util.Iterator;

public class SetOperators {
	public static void main(String[] args) {
		HashSet<Integer> nums = new HashSet<Integer>();
		nums.add(10);
		nums.add(20);
		nums.add(40);
		nums.add(70);
		nums.add(30);
		System.out.println(nums);
		System.out.println(nums.size());
		
		for(Integer num :nums) {
			System.out.println(num);
		}
		System.out.println("___________________________");
		
		Iterator<Integer> iterator = nums.iterator();
		while(iterator.hasNext()) {
			System.out.println(iterator.next());
			
		}
		
	}

}
