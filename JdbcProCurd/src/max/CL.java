package max;

import java.util.Scanner;

public class CL {
public static void main(String[] args) {
	Scanner s = new Scanner(System.in);
	System.out.println("Enter ID");
	int id =Integer.parseInt(s.nextLine());
	System.out.println("Enter name");
	String n = s.nextLine();
	System.out.println("Addd");
	String add = s.nextLine();
	
	EmpDAo empDAo=new EmpDAo();
	if(empDAo.insert(id, n, add))
	{
		System.out.println("SUCCESSSSS");
	}
	else
	{
		System.out.println("FAILLLL");
	}
}
}
