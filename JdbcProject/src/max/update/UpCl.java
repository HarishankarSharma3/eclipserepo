package max.update;

import max.UserDAO;

public class UpCl {
	public static void main(String[] args) {
		UserDAO userDAO = new UserDAO();


if(userDAO.update("369", "sadab malik", "9865742013"))
{
System.out.println("successFully");	

}
else
{
	
	System.out.println("failed plzz try again"); 
}

	}

}
