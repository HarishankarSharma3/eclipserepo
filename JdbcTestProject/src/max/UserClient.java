
package max;
import java.util.Scanner;
public class UserClient {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your Id-");
        int id = sc.nextInt();
        sc.nextLine();
        System.out.println("Enter your name-");
        String name = sc.nextLine();
        System.out.println("Enter your address-");
        String address = sc.nextLine();
        System.out.println("Enter your phone");
        String phone = sc.nextLine();
        User ub = new User();
        ub.setId(id);
        ub.setName(name);
        ub.setAddress(address);
        ub.setPhone(phone);        
        
        UserDao ubb = new UserDao();
        if(ubb.insertData(ub)) {
            System.out.println("Data successfully insert into database");
        } else {
            System.out.println("Failed plz try again....");
        }
    }
}