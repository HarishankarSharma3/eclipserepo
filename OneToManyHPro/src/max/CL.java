package max;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class CL {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		Father f = new Father();
		List<Child>  l = new ArrayList<Child>();
		System.out.println("Enter Your Father Name:-");
		f.setFname(sc.nextLine());
		System.out.println("Enter Your Address:-");
		f.setAdd(sc.nextLine());
		System.out.println("----Child Details----");
		while(true)
		{
			Child c = new Child();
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
		ParentsDAO parentsDAO = new ParentsDAO();
		if(parentsDAO.insertData(f))
		{
			System.out.println("SuccessFull");
		}
		else{
			System.out.println("faild plzz try again");
		}
		
	}

}
