package set;

import java.util.Set;

public class Cl {
	public static void main(String[] args) {
		EmpSet emp = new EmpSet();
		 Set<Emp> h = emp.getData();
		 for(Emp d:h)
		 {
			 System.out.println(d.getId()+ " " +d.getName());
		 }
	}
	

}
