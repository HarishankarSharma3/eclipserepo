package lst;
import java.util.LinkedList;
import java.util.List;

public class LinkedListTest {
	public static void main(String[] args) {
		LinkedList<String> l = new LinkedList<String>();
		l.add("Shankar");
		l.add("Raju");
		l.add("Pintu");
		l.add("ravikm");
		l.add("Alluarjun");
       	l.add("arjun");
        l.add("Pinkuya");
		l.add("saurabh");
System.out.println(l);
l.addFirst("Harry");
System.out.println(l);
l.add(3, "Ravishankar");
System.out.println(l);
		
	}

}
