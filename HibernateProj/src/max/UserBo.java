package max;

public class UserBo {
	public boolean getUserDetail(UserBean userBean)
	{
		UserDto userDto = new UserDto();
		userDto.setUserName(userBean.getUserName().toUpperCase());
		userDto.setUserAddres(userBean.getUserAddres());
		userDto.setUserPhone(userBean.getUserPhone());
		userDto.setUserCity(userBean.getUserCity());
		UserDAO userDAO = new UserDAO();
		return userDAO.getVerfiyDetail(userDto);
		
	}

}
