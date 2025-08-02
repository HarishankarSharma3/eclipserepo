package BasicColle;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class CollTest {

	public static void main(String[] args) {
		List<String> l = new ArrayList<String>();
		l.add("Shankar");
		l.add("Raju");
		l.add("Pintu");
		l.add("ravikm");
		l.add("Alluarjun");
       	l.add("arjun");
        l.add("Pinkuya");
		l.add("saurabh");
		String small = l.get(0);
		String large= l.get(0);
		for(String p:l)
		{
		 if(p.length()> large.length()){
		large = p;

		}
		if(p.length()< small.length()){
		small= p;

		}

		} System.out.println("lager String is :"+large);

		 System.out.println("small String is :"+small);


}}
