package map;

import java.util.HashMap;
import java.util.Map;

public class MapDemo {
	public static void main(String[] args) {
		  Map<Integer, String> studentMap = new HashMap<>();
		  studentMap.put(3, "Rahul");
		  studentMap.put(4, "Pankaj");
		  
		  studentMap.put(89, "Mohan");
		  studentMap.put(56, "Vishun");

	        // Accessing values
	        System.out.println("Student with ID 3: " + studentMap.get(3)); // Bob

	        // Iterating over keys and values
	        for (Map.Entry<Integer, String> entry : studentMap.entrySet()) {
	            System.out.println("ID: " + entry.getKey() + ", Name: " + entry.getValue());
	        }

	        // Checking if a key exists
	        System.out.println("Contains ID 89? " + studentMap.containsKey(89)); // false

	        // Removing an entry
	        //studentMap.remove(56);

	        System.out.println("Final Map: " + studentMap);
	    }
	
		  
	

}
