package max;

import java.util.Scanner;

public class UserCl {
	public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	System.out.println("Enter UserId:-");
	int id = sc.nextInt();
	sc.nextLine();
	System.out.println("Enter UserName:-");
	String name = sc.nextLine();
		System.out.println("Enter UserPhone:-");
		String phone = sc.nextLine();
		
		System.out.println("Enter UserAddres:-");
		String address = sc.nextLine();
		
		UserBean ub = new UserBean();
		ub.setId(id);
		ub.setName(name);
		ub.setPhone(phone);
		ub.setAddress(address);
		UserDAO userDAO = new UserDAO();
		if(userDAO.insertData(ub))
		{
			System.out.println("SucessfullY Insert Data in DataBase");
		}
		else{
			System.out.println("Failed..Plzz Try Again...");
		}
	
	}

}
