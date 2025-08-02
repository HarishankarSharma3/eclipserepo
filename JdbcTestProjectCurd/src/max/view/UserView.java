package max.view;

import java.util.List;

import max.UserBean;
import max.UserDao;

public class UserView {
	public static void main(String[] args) {
		UserDao userDao = new UserDao();
		List<UserBean> lsts = userDao.viewUserDetail();
		for(UserBean p:lsts)
		{
			
			System.out.println(p.getUserId()+"--"+p.getUserName()+"--"+p.getUserPhone()+"--"+p.getUserCity()+"--"+p.getQulification()+"--"+p.getUserEmail()+"--"+p.getUserPassword());
		}
	}

}
