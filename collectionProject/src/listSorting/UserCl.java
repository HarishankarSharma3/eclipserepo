package listSorting;
import java.util.List;

public class UserCl {
    public static void main(String[] args) {
        UserSorting userSorting = new UserSorting();
        List<User> u = userSorting.getUserDetail();
        for (User p : u) {
            System.out.println(p.getUserId() + " " + p.getUserName() + " " + p.getUserCity());
        }
    }
}