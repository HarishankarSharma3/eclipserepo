package max;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.Transaction;

public class ModifiyClient {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		Father f = new Father();
		List<Child>  l = new ArrayList<Child>();
		System.out.println("Father id");
		int fid=Integer.parseInt(sc.nextLine());
		System.out.println("Enter Your Father Name:-");
		f.setFname(sc.nextLine());
		System.out.println("Enter Your Address:-");
		f.setAdd(sc.nextLine());
		f.setFid(fid);
		System.out.println("----Child Details----");
		while(true)
		{
			Child c = new Child();
			System.out.println("child id");
			int cid=Integer.parseInt(sc.nextLine());
			c.setCid(cid);
			System.out.println("Enter your Child Name:-");
			c.setCname(sc.nextLine());
			System.out.println("Enter your Gndr:-");
			c.setGndr(sc.nextLine());
			System.out.println("Child Y/N");
			String yn = sc.nextLine();
			l.add(c);
			if(yn.equalsIgnoreCase("N"))
			{
				break;
			}
		}
		f.setClist(l);
		Session ss = SessionUtility.getSesssionn();
		Transaction tx = ss.beginTransaction();
		ss.saveOrUpdate(f);
		tx.commit();
		System.out.println("update");
	}

}
