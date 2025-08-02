package max;

public class Emp {
	
	int id;
	String name;
	String add;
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
	public String getAdd() {
		return add;
	}
	public void setAdd(String add) {
		this.add = add;
	}
	public Emp(int id, String name, String add) {
		super();
		this.id = id;
		this.name = name;
		this.add = add;
	}
	

}
