package list;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import set.Emp;

public class ListSortingTest {

	public List<Emp> getData()
	{
		List<Emp> s = new ArrayList<Emp>();
		
		 Emp e = new Emp();
		 e.setId(2);
		 e.setName("nhnjk");
		 s.add(e);
		// System.out.println(e.hashCode());
			
		 
		 Emp e1 = new Emp();
		 e1.setId(6);
		 e1.setName("yyujomk");
		 s.add(e1);
		// System.out.println(e1.hashCode());
			
		 
		 Emp e2 = new Emp();
		 e2.setId(56);
		 e2.setName("ijum");
		 s.add(e2);
		// System.out.println(e2.hashCode());
			
		 Emp e3 = new Emp();
		 e3.setId(87);
		 e3.setName("amit");
		 s.add(e3);
		//System.out
		 Collections.sort(s);
		return s;
	}
}
