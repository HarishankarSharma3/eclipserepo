package max;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class UserDAO {
	
public boolean insertData(UserBean ub)
{
	try {
		Connection con = ConUtility.getConnnn();
		PreparedStatement ps = con.prepareStatement("insert into  usr values(?,?,?,?)");
		ps.setInt(1, ub.getUserId());
		ps.setString(2, ub.getUserName());
		ps.setString(3, ub.getUserCantanctNumber());
        ps.setString(4, ub.getEmail());
        int i = ps.executeUpdate();
        
        if(i>0)
        {
        	return true;
        }
        
	} catch (Exception e) {
		e.printStackTrace();
	}
	return false;

}
public void getUserDetail(UserBean ub)
{ try {
	Connection con = ConUtility.getConnnn();
	PreparedStatement ps = con.prepareStatement("select * from usr where UserId=? ");
	ps.setInt(1, ub.getUserId());
	ps.setString(2, ub.getUserName());
	ps.setString(3, ub.getUserCantanctNumber());
    ps.setString(4, ub.getEmail());
    int i = ps.executeUpdate();
	
} catch (Exception e) {
e.printStackTrace();
}
	

}




}
