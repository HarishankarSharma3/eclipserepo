package max;

import java.util.Scanner;

public class UserClient {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter your Name:-");
		String name = sc.nextLine();
		System.out.println("Enter your Addres:-");
		String add = sc.nextLine();
		System.out.println("Enter your phone:-");
		String phone = sc.nextLine();
		System.out.println("Enter your city:-");
		String city = sc.nextLine();
		
		UserBean userBean = new UserBean();
		userBean.setUserName(name);
		userBean.setUserAddres(add);
		userBean.setUserPhone(phone);
		userBean.setUserCity(city);
		
		UserBo userBo = new UserBo();
		if(userBo.getUserDetail(userBean))
		{
			System.out.println("SuccessFully intsert in Db");
		}
		else {
			System.out.println("Faill Plzz Try Again");
		}
	}

}
