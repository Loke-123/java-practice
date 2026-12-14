package collections;

import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.TreeSet;

public class TreeSetOperation {
	public static void main(String[] args) {
		
		Set<Integer> nums = new TreeSet<Integer>();
	       nums.add(10);
	       nums.add(50);
	       nums.add(20);
	       nums.add(70);
	       nums.add(40);
	       nums.add(90);
	       nums.add(15);
	       nums.add(24);
		System.out.println(nums);
		
		
		Set<String> names = new TreeSet<String>(Arrays.asList("Happy","joy","chill"));
		System.out.println(names);
		
		Set<Integer> numsLinked = new LinkedHashSet<Integer>();
		numsLinked.add(10);
		numsLinked.add(40);
		numsLinked.add(60);
		numsLinked.add(80);
		numsLinked.add(100);
		System.out.println(numsLinked);
	}

}
