package max;

import java.util.Scanner;

public class Client {
public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	System.out.println("Enter your id");
	String id = sc.nextLine();
	System.out.println("Enter your name");
	String n = sc.nextLine();
	System.out.println("Enter your phone");
	String p = sc.nextLine();
	System.out.println("Enter your Addres");
	String add = sc.nextLine();
	UserBean ub = new UserBean();
	ub.setId(id);
	ub.setName(n);
	ub.setPhone(p);
	ub.setAddres(add); 
	
	UserDao userdao = new  UserDao();
	if(userdao.inserData(ub))
	{
		System.out.println("successFully insert in Database");
	}
	else
		System.out.println("Failed Error Your program");

	//System.out.println(ub.getId() +  "" + ub.getName() +"  "+  ub.getPhone()+  " " +ub.getAddres() );
	
}
}
