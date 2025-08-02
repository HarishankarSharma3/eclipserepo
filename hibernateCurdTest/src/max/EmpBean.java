package max;

public class EmpBean {
	private int id;
	private String name;
	private String phone;
	private String add;
	private String education;
	
	private String emailId;
	private String password;
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getPhone() {
		return phone;
	}
	public void setPhone(String phone) {
		this.phone = phone;
	}
	public String getAdd() {
		return add;
	}
	public void setAdd(String add) {
		this.add = add;
	}
	public String getEducation() {
		return education;
	}
	public void setEducation(String education) {
		this.education = education;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	public String getEmailId() {
		return emailId;
	}
	public void setEmailId(String emailId) {
		this.emailId = emailId;
	}
	@Override
	public String toString() {
		return "EmpBean [id=" + id + ", name=" + name + ", phone=" + phone + ", add=" + add + ", education="
				+ education + ", password=" + password + ", emailId=" + emailId + "]";
	}
	public EmpBean() {
		super();
		// TODO Auto-generated constructor stub
	}
	public EmpBean(int id, String name, String phone, String add, String education, String password, String emailId) {
		super();
		this.id = id;
		this.name = name;
		this.phone = phone;
		this.add = add;
		this.education= education;
		this.password = password;
		this.emailId = emailId;
	}
	
	
	
 	
	

}
