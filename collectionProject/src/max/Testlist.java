package max;

import java.util.ArrayList;
import java.util.List;

public class Testlist {
	public static List<Object> getData() {
		List<Object> list = new ArrayList<Object>();
		Emp e = new Emp();
		e.setEid(10);
		e.setName("Rahul");
		list.add(e);
		list.add("Ram is good boy");
		list.add(new User(2, "Ravi"));
		Emp e1 = new Emp();
		e1.setEid(11);
		e1.setName("pawan");
		list.add(e1);

		User u = new User(2, "Pankaj");
		list.add(u);

		return list;

	}
}
