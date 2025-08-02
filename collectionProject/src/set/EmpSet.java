package set;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

public class EmpSet {
	public Set<Emp> getData()
	{
		Set<Emp> s = new HashSet<Emp>();
		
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
		//System.out.println(e3.hashCode());
		return s;
		
	}

}
