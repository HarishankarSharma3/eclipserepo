package max.view;

import max.UserDAO;
import max.UserDTO;

import java.util.List;
import java.util.Scanner;

public class ViewCl {
	public static void main(String[] args) {
		UserDAO userDAO = new UserDAO();
		List<UserDTO> list = userDAO.viewDetail("55");

		for (UserDTO p : list) {
			System.out.println(p.getCountry() + " - " + p.getName() + " - " + p.getPhone() + " - " + p.getRid()
					+ " - " + p.getUid()+ " - " + p.getUflag() + " - " + p.getDateTime());
		}

		/*Scanner sc = new Scanner(System.in);
		System.out.println("Enter your uid");
		String uid = sc.nextLine();
		UserDTO up = userDAO.viewDetail(uid);
				System.out.println(p.getCountry() + " - " + p.getName() + " - " + p.getPhone() + " - " + p.getRid()
					+ " - " + p.getUid()+ " - " + p.getUflag() + " - " + p.getDateTime());
*/
	}

}
