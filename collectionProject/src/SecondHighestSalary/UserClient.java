package SecondHighestSalary;

public class UserClient {
	public static void main(String[] args) {
		User[] user = new User[3];
		user[0]= new User(4,"Razz",15000);
		user[1]= new User(74,"Pawan",14780);
		user[2]= new User(46,"Vishun",13250);

		
		user[0].showData();
		user[1].showData();
		user[2].showData();
	}

}
