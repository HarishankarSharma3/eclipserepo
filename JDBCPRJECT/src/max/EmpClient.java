package max;

import java.util.Scanner;

public class EmpClient {
	 public static void main(String[] args) {
		
		 Scanner sc=new Scanner(System.in);
		 System.out.println("Enter your id:");
		 int id = sc.nextInt();
		 sc.nextLine();
		 System.out.println("Enter your name:");
		 String name = sc.nextLine();
		 
		 System.out.println("Enter your phone");
		 String phone = sc.nextLine();
		 
		 System.out.println("Enter your city:");
		 String city = sc.nextLine();
		 
		 System.out.println("Enter your About:");
		 String about = sc.nextLine();
		 
		 EmpBean eB = new EmpBean();
		 eB.setId(id);
		 eB.setName(name);
		 eB.setPhone(phone);
		 eB.setCity(city);
		 eB.setAbout(about);
		 
		EmpDao empDao = new  EmpDao();
		if(empDao.insertEmpData(eB)){
			System.out.println("SuccessFully insert Data In Data Base....!");
		}else{
			System.out.println("Plzz Try Again.......");
		}
		 
	}
}
