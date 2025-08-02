package max.update;

import java.util.Scanner;

import max.EmpBean;
import max.EmpDao;

public class UpdateCl {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Your Id:-");
		int id = sc.nextInt();
		sc.nextLine();
		System.out.println("Enter your Name");
		String name = sc.nextLine();
		System.out.println("Enter your Phone");
		String phone = sc.nextLine();
		System.out.println("Enter your Addres");
		String add = sc.nextLine();
		System.out.println("Enter your education");
		 String education = sc.nextLine();  
		 System.out.println("Enter your emailId");
		 String emailId = sc.nextLine();
		 System.out.println("Enter your password");
		 String password = sc.nextLine();
		 
		EmpBean empBean = new  EmpBean();
		empBean.setId(id);
		empBean.setName(name);
		empBean.setPhone(phone);
		empBean.setAdd(add);
		empBean.setEducation(education);
		empBean.setEmailId(emailId);
		empBean.setPassword(password);
		EmpDao empDao = new EmpDao();
		if(empDao.updateEmp(empBean))
		{
			System.out.println("Succesfully insert in data base");
		}
		else{
			System.out.println("Failed plzz try again....");
		}
		
		sc.close();
		
	   }
	

}

