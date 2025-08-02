package max;

import java.util.Scanner;


public class UserClient {
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter userId:");
		int userId = sc.nextInt();
		sc.nextLine(); // Consume newline left by nextInt()

		System.out.println("Enter UserName:");
		String name = sc.nextLine();

		System.out.println("Enter userNumber:");
		String userNumber = sc.nextLine();

		System.out.println("Enter EmailId:");
		String email = sc.nextLine();

		// Create and set values in UserBean
		UserBean ub = new UserBean();
		ub.setUserId(userId);
		ub.setUserName(name);
		ub.setUserCantanctNumber(userNumber); // Ensure method name is correct
		ub.setEmail(email);

		// Create DAO instance and insert data
		UserDAO userDAO = new UserDAO();
		if (userDAO.insertData(ub)) {
			System.out.println("Insert Data successfully......");
		} else {
			System.out.println("Plzz Try Again...");
		}
		
		sc.close(); // Close scanner to prevent resource leak
	}
}
