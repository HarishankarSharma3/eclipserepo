package max;

import java.util.Scanner;

public class Client {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter your id:");
		int id = sc.nextInt();
	 sc.nextLine();
		System.out.println("Enter your name:");
		String name = sc.nextLine();
		System.out.println("Enter your email:");
		String email = sc.nextLine();
		System.out.println("Enter your phone");
		String phone = sc.nextLine();
		
		UserBean ub = new UserBean();
		ub.setId(id);
		ub.setName(name);
		ub.setEmail(email);
		ub.setPhone(phone);
		
		UserDao userDao = new UserDao();
		
		if(userDao.insertUserData(ub))
		{
			System.out.println("Succesfully insert data in data base");
		}
		
		System.out.println("Failed plzz try again.......");
	}
	

}
