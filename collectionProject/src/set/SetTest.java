package set;

import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.TreeSet;

public class SetTest {
 public static void main(String[] args) {
	// no oder mantain
	//Set<String> s = new HashSet<String>();
	 
	//Set<String> s = new LinkedHashSet<String>();
	 Set<String> s = new TreeSet<String>();
	s.add("ईशान");
	s.add("आर्यन");
	s.add("आयुष");
	s.add("गगन");
	System.out.println(s);
	Iterator<String> it = s.iterator();
	
	while(it.hasNext())
	{
		String p = it.next();
		System.out.println(p);
	}
	System.out.println("----दूरी----");
	for(String p:s)
	{
		
		System.out.println(p);
	}
}
}
