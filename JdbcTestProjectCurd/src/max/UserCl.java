package max;

import java.util.Scanner;

public class UserCl {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Your Id");
		int userId = sc.nextInt();
		sc.nextLine();
		System.out.println("Enter your Name");
		String userName = sc.nextLine();
		System.out.println("Enter your Phone");
		String userPhone = sc.nextLine();
		System.out.println("Enter Your Address");
		String userAdd = sc.nextLine();
		System.out.println("Enter Your City");
		String userCity = sc.nextLine();
		System.out.println("Enter your Qulification");
		String Qulification = sc.nextLine();
		System.out.println("Enter your Email");
		String userEmail = sc.nextLine();
		System.out.println("Enter Your password");
		String userPassword = sc.nextLine();
		
		UserBean ub = new UserBean();
		ub.setUserId(userId);
		ub.setUserName(userName);
		ub.setUserPhone(userPhone);
		ub.setUserAdd(userAdd);
		ub.setUserCity(userCity);
		ub.setQulification(Qulification);
		ub.setUserEmail(userEmail);
		ub.setUserPassword(userPassword);
		UserDao userDao = new UserDao();
		
		if(userDao.insertUserDeatil(ub))
		{
			System.out.println("SuccessFull insert Data in dataBase");
		}else{

		System.out.println("Failed plzz try again.......");
		
		}
		
	}

}
