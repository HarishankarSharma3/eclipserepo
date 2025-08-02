package max;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Start {
	public static void main(String[] args)throws IOException {
		System.out.println("Welcome to student management App ");
		
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		while(true)
		{
			System.out.println("PRESS 1 to Add Student");
			System.out.println("PRESS 2 to Delete Student");
			System.out.println("PRESS 3 to Display Student");
			System.out.println("PRESS 4 to Exit App");
			int c=Integer.parseInt(br.readLine());
			
			if(c==1)
			{
				//add student...
				System.out.println("Enter user name");
				String name = br.readLine();
				
				System.out.println("Enter user phone");
				String phone = br.readLine();
				
				System.out.println("Enter user city");
				String city = br.readLine();
				
				Student st = new Student(name,phone,city);
				boolean answer = StudentDao.insertData(st);
				
				if(answer){
					
					System.out.println("Successfully.... ");
				}
				else
					System.out.println("Something went wrong try again....");
				System.out.println(st);
			}
			else if(c==2)
			{
				//delete student
			}
			else if(c==3)
			{
				//display student
			}
			else if(c==4)
			{
				//exit app
				break;
			}
			else
			{
				
			}
		}
		System.out.println("Thankyou for using my Application.....");
		System.out.println("See you soon.....");
		
	}

}
