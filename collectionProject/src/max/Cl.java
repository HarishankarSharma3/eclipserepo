package max;

import java.util.List;

public class Cl {
	public static void main(String[] args) {
		List<Object> list = Testlist.getData();
		for (Object p : list)
		{

			if(p instanceof Emp)
			{
			Emp ee = (Emp) p;
			System.out.println(ee.getEid() + " " + ee.getName());
			}
			else if(p instanceof User) 
			{
				User u=(User)p;
				System.out.println(u.uid + " " +u.name);
			}
			else if(p instanceof String)
			{
				String s = (String)p;
				System.out.println(s);
			}
		}
	}

}
