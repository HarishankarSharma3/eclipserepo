package SecondHighestSalary;

public class User {

	int id;
	String name;
	double salary;

	public User(int id, String name, double salary) {
		this.id = id;
		this.name = name;
		this.salary = salary;

	}

	public void showData() {

		System.out.println(id + " " + name + " " + salary);
	}
}
