package max;

public class UserBean {

	String Id;
	String Name;
	String Phone;
	String Addres;
	public String getId() {
		return Id;
	}
	public void setId(String id) {
		Id = id;
	}
	public String getName() {
		return Name;
	}
	public void setName(String name) {
		Name = name;
	}
	public String getPhone() {
		return Phone;
	}
	public void setPhone(String phone) {
		Phone = phone;
	}
	public String getAddres() {
		return Addres;
	}
	public void setAddres(String addres) {
		Addres = addres;
	}
	@Override
	public String toString() {
		return "UserBean [Id=" + Id + ", Name=" + Name + ", Phone=" + Phone + ", Addres=" + Addres + "]";
	}
	
	
	
}
