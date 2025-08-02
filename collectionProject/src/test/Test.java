package test;

import java.util.ArrayList;
import java.util.List;

public class Test {
	public static void main(String[] args) {
		List<Object>l=new ArrayList<Object>();
		
		l.add("Shankar");
		System.out.println("--Before--" +l);
		l.add(0, "Harry");
		l.remove(1);
		System.out.println("--After--" +l);
		
		
	}

}
