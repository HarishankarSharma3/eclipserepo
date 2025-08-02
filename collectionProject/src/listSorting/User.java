package listSorting;
import java.util.*;

public class User implements Comparable<User> {
    private int userId;
    private String userName;
    private String userCity;

    // Getters and Setters
    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getUserCity() {
        return userCity;
    }

    public void setUserCity(String userCity) {
        this.userCity = userCity;
    }

    // Implement Comparable for sorting by userId
    @Override
    public int compareTo(User other) {
        return Integer.compare(this.userId, other.userId);
    }

    // toString() for better output readability
    @Override
    public String toString() {
        return "User{Id=" + userId + ", Name='" + userName + "', City='" + userCity + "'}";
    }
}

/*@Override
public int compareTo(User u) {
 if(userId==u.getUserId())
	return 0;
 else if(userId>u.userId)
	 return 1;
 else
	 return-1;
}
*/

	
	
	

