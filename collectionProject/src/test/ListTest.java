package test;



import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class ListTest {

	public static void main(String[] args) {
		List<String> list = new ArrayList<String>();
		list.add("A");
		list.add("B");
		list.add("C");
		list.add("D");
		list.add("E");
		list.add("F");
		
      System.out.println("--Before--"+list.size());
       for(int i=0;i<list.size();i++)
       {
    	   String p = list.get(i);
    	   System.out.println(p);
    	   //list.remove(i);
       }
      System.out.println("------");
       Iterator<String> it = list.iterator();
      while(it.hasNext())
      {
    	  String q = it.next();
    	  System.out.println(q);
    	  it.remove();
      }
      System.out.println("For each loop");
      for(String r:list)
      {
    	  System.out.println(r);
      }
      System.out.println("--After--"+list.size());
	}
}
