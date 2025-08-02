package maxit;

import java.util.ArrayList;
import java.util.List;

public class ListTest {
	public static void main(String[] args) {
		List<String> list = new ArrayList<String>();
		list.add("sdfghj");
		list.add("zdxfcghjkl");
		list.add("sdfghj");
		for( String p:list)
		{
			System.out.println(p);
		}
	}
	

} 
