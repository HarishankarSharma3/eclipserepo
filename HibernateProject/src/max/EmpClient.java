package max;

import java.util.Scanner;

public class EmpClient {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter your name:-");
		String name = sc.nextLine();
		System.out.println("Enter Your Addres:-");
		String add = sc.nextLine();
		System.out.println("Enter your phoneNumber:-");
		String phone = sc.nextLine();
		System.out.println("Enter your Education:-");
		String edu = sc.nextLine();

	  EmpBean empBean = new  EmpBean();
	     empBean.setName(name);
	     empBean.setAddres(add);
	     empBean.setPhone(phone);
	     empBean.setEducation(edu);
	     EmpBo empBo = new EmpBo();
	     if(empBo.getEmpDetail(empBean))
	 	{
	 		System.out.println("Successs");
	 	}
	 	else
	 	{
	 		System.out.println("FAILLL");
	 	}
	  
	}
	
}
