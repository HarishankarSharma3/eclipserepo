package max;

import java.util.List;

public class HQLCL {
public static void main(String[] args) {
	UserDAO userDAO = new UserDAO();
	//List<UserDto> list = userDAO.viewById(3);
	List<UserDto> list = userDAO.viewByCriteria();
	for(UserDto p:list)
	{
		System.out.println(p.getUserId() +  "--" + p.getUserName() + "--" + p.getUserAddres() +  "--" + p.getUserPhone() + "--" + p.getUserCity());
	}
	
}
}
