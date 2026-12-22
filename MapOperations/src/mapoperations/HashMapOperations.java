package mapoperations;

import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

public class HashMapOperations {
	
	public static void main(String[] args) {
		
		HashMap<String,Integer> map = new HashMap<String,Integer>();
		
		map.put("English",45);
		map.put("Telugu",75);
		map.put("Hindi",90);
		map.put("Maths",85);
		map.put("Social",65);
		map.put(null, 2);
		map.put(null, null);
		map.put("Social",null);
		map.put("English",null);
	   System.out.println(map);
	   
	   System.out.println(map.get(90));
	   System.out.println(map.containsKey("Social"));
       map.remove("Social");
       System.out.println(map.containsKey("Social"));
       System.out.println("_____________________");
       
       for(Map.Entry<String,Integer> entry :map.entrySet()) {
    	   System.out.println(entry.getKey()+ " :"+entry.getValue());
       }
       
       for(String key :map.keySet()) {
    	   System.out.println(map + " :" +map.get(key));
       }
       
       Set<String> keyset = map.keySet();
       System.out.println(keyset);
       Collection<Integer> values = map.values();
       System.out.println(values);
       System.out.println(".....................");
       TreeMap<String,Integer> treemap = new TreeMap<String,Integer>();
		
       treemap.put("English",45);
       treemap.put("Telugu",75);
       treemap.put("Hindi",90);
       treemap.put("Maths",85);
       treemap.put("Social",65);
       treemap.put("Social",null);
       treemap.put("English",null);
       
	   System.out.println(treemap);
	   

		LinkedHashMap<String,Integer> linkedmap = new LinkedHashMap<String,Integer>();
		
		linkedmap.put("English",45);
		linkedmap.put("Telugu",75);
		linkedmap.put("Hindi",90);
		linkedmap.put("Maths",85);
		linkedmap.put("Social",65);
		linkedmap.put(null, 2);
		linkedmap.put(null, null);
		linkedmap.put("Social",null);
		linkedmap.put("English",null);
	   System.out.println(linkedmap);
		
	}
	
} 