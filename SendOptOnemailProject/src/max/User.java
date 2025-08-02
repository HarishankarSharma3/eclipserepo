package max;

public class User {

	private String name;
	private String email;
	private  String mobile;
	private String dob;
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getMobile() {
		return mobile;
	}
	public void setMobile(String mobile) {
		this.mobile = mobile;
	}
	public String getDob() {
		return dob;
	}
	public void setDob(String dob) {
		this.dob = dob;
	}
	public User(String name, String email, String mobile, String dob) {
		super();
		this.name = name;
		this.email = email;
		this.mobile = mobile;
		this.dob = dob;
	}
	@Override
	public String toString() {
		return "User [name=" + name + ", email=" + email + ", mobile=" + mobile + ", dob=" + dob + "]";
	}
	
	
	
	
	

}
