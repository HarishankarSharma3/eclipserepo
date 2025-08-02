package max;

import java.util.Scanner;

public class Client {
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter your id:-");
         int id = sc.nextInt();
         sc.nextLine();
         System.out.println("Enter your name:-");
         String name = sc.nextLine();
         System.out.println("Enter your phone:-");
         String phone = sc.nextLine();
         System.out.println("Enter your Addrss:-");
         String address = sc.nextLine();
         User user = new User();
         user.setId(id);
         user.setName(name);
         user.setPhone(phone);
         user.setAddress(address);
         
         UserDAO userDao = new UserDAO();
         if(userDao.insertData(user)){
        	 
        	 System.out.println("SucceFully insert data in database");
         }
         else
          System.out.println("Failled Plz try agin......");
		
	}

}
