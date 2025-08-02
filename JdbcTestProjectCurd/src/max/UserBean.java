package max;

public class UserBean {
	private int userId;
	private String  userName;
	private String userPhone;
	private String userAdd;
	private String userCity;
	private String Qulification;
	private String  userEmail;
	private String userPassword;
	public int getUserId() {
		return userId;
	}
	public void setUserId(int userId) {
		this.userId = userId;
	}
	public String getUserName() {
		return userName;
	}
	public void setUserName(String userName) {
		this.userName = userName;
	}
	public String getUserPhone() {
		return userPhone;
	}
	public void setUserPhone(String userPhone) {
		this.userPhone = userPhone;
	}
	public String getUserAdd() {
		return userAdd;
	}
	public void setUserAdd(String userAdd) {
		this.userAdd = userAdd;
	}
	public String getUserCity() {
		return userCity;
	}
	public void setUserCity(String userCity) {
		this.userCity = userCity;
	}
	public String getQulification() {
		return Qulification;
	}
	public void setQulification(String qulification) {
		Qulification = qulification;
	}
	public String getUserEmail() {
		return userEmail;
	}
	public void setUserEmail(String userEmail) {
		this.userEmail = userEmail;
	}
	public String getUserPassword() {
		return userPassword;
	}
	public void setUserPassword(String userPassword) {
		this.userPassword = userPassword;
	}
	public UserBean() {
		super();
		// TODO Auto-generated constructor stub
	}
	@Override
	public String toString() {
		return "UserBean [userId=" + userId + ", userName=" + userName + ", userPhone=" + userPhone + ", userAdd="
				+ userAdd + ", userCity=" + userCity + ", Qulification=" + Qulification + ", userEmail=" + userEmail
				+ ", userPassword=" + userPassword + "]";
	}
	public UserBean(int userId, String userName, String userPhone, String userAdd, String userCity, String qulification,
			String userEmail, String userPassword) {
		super();
		this.userId = userId;
		this.userName = userName;
		this.userPhone = userPhone;
		this.userAdd = userAdd;
		this.userCity = userCity;
		Qulification = qulification;
		this.userEmail = userEmail;
		this.userPassword = userPassword;
	}
	
	
}
