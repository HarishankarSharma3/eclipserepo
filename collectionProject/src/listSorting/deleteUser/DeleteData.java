package listSorting.deleteUser;
import java.util.List;

import listSorting.User;
import listSorting.UserSorting;
public class DeleteData {
    public static void main(String[] args) {
        UserSorting u = new UserSorting();
        System.out.println(u.deleteUser(104)); // Remove user with userId 105

        // Print updated list
        List<User> p = u.getUserDetail();
        for (User h : p) {
            System.out.println("------"+h); // Print user details correctly
        }
    }
}

