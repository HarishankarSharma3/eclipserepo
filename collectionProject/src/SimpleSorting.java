import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class SimpleSorting {
	public static void main(String[] args) {
		List<String> l = new ArrayList<String>();
		l.add("Shankar");
		l.add("Raju");
		l.add("Pintu");
		l.add("ravi");
		l.add("Allu");
       	l.add("arjun");
        l.add("Pinku");
		l.add("saurabh");
       System.out.println(l);
		Collections.sort(l);
		List<String> ll = Collections.synchronizedList(l);
		synchronized (ll){
		System.out.println(l);
		for(String p:l)
		{
			System.out.println(p);
		}
		System.out.println("-----");
		for(int i=l.size()-1;i>=0;i--)
		{
			System.out.println(l.get(i));
		}
	}}
}
