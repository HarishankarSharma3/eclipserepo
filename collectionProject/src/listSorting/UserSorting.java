package listSorting;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class UserSorting {
    private List<User> userList; // Store the list in an instance variable

    public UserSorting() {
        userList = new ArrayList<>();
        loadUserData();
    }

    private void loadUserData() {
        userList.clear(); // Clear list before reloading
        User user = new User();
        user.setUserId(101);
        user.setUserName("Aman");
        user.setUserCity("Noida");
        userList.add(user);

        User user1 = new User();
        user1.setUserId(105);
        user1.setUserName("Pawan");
        user1.setUserCity("Delhi");
        userList.add(user1);

        User user2 = new User();
        user2.setUserId(104);
        user2.setUserName("Raju");
        user2.setUserCity("Patna");
        userList.add(user2);

        User user3 = new User();
        user3.setUserId(107);
        user3.setUserName("Monika");
        user3.setUserCity("Sasaram");
        userList.add(user3);

        User user4 = new User();
        user4.setUserId(112);
        user4.setUserName("Aradhya");
        user4.setUserCity("BKJ");
        userList.add(user4);

        // Sort the list
        Collections.sort(userList);
    }

    public List<User> getUserDetail() {
        return new ArrayList<>(userList); // Return a copy to avoid modifying the original list
    }

    public List<User> deleteUser(int userId) {
        userList.removeIf(user -> user.getUserId() == userId);
        return new ArrayList<>(userList); // Return updated list
    }
}