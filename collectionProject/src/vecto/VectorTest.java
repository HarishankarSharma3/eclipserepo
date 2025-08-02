package vecto;

import java.util.Enumeration;
import java.util.Iterator;
import java.util.Vector;

public class VectorTest {
	public static void main(String[] args) {
		Vector<String> v = new Vector<String>();
		v.add("golu");
		v.add("molu");
		v.add("banty");
		System.out.println(v);
		Iterator<String> it = v.iterator();
		while(it.hasNext())
		{
			String q = it.next();
			System.out.println(q);
		}
		System.out.println("------");
		Enumeration<String> e = v.elements();
		while( e.hasMoreElements())
		{
			String p = e.nextElement();
			System.out.println(p);
		}
	}

}
