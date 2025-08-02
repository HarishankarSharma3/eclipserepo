package max;

import java.util.ArrayList;
import java.util.List;

public class TestList {
	public List<Emp>  getData()
	{
		
	List<Emp> l = new ArrayList<Emp>();
	Emp e = new Emp(1,"Sachin","noida");
	
	l.add(e);
    Emp e1 = new Emp(2,"Aman","Hyd");
	
	l.add(e1);
		return  l;	
		
	}

	public static void main(String[] args) {
		TestList t = new TestList();
		t.getData();
		
	}
}
