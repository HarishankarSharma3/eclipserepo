package maxit;

public class EmpBean {
	
	String firstname;
	String lastname;
	String email;
	String mobile;
	String address;
	String branch;
	String year;
	String percentage;
	public String getFirstname() {
		return firstname;
	}
	public void setFirstname(String firstname) {
		this.firstname = firstname;
	}
	public String getLastname() {
		return lastname;
	}
	public void setLastname(String lastname) {
		this.lastname = lastname;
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
	public String getAddress() {
		return address;
	}
	public void setAddress(String address) {
		this.address = address;
	}
	public String getBranch() {
		return branch;
	}
	public void setBranch(String branch) {
		this.branch = branch;
	}
	public String getYear() {
		return year;
	}
	public void setYear(String year) {
		this.year = year;
	}
	public String getPercentage() {
		return percentage;
	}
	public void setPercentage(String percentage) {
		this.percentage = percentage;
	}
	@Override
	public String toString() {
		return "EmpBean [firstname=" + firstname + ", lastname=" + lastname + ", email=" + email + ", mobile=" + mobile
				+ ", address=" + address + ", branch=" + branch + ", year=" + year + ", percentage=" + percentage + "]";
	}
	
	
	
	
	

}
