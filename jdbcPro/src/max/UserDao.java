package max;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class UserDao {
	
	public boolean inserData(UserBean ub)
	{
		try {
			Connection con = ConUtility.getConnnn();
			PreparedStatement ps = con.prepareStatement("insert into shankar values(?,?,?,?)");
			ps.setString(1, ub.getId());
			ps.setString(2, ub.getName());
			ps.setString(3, ub.getPhone());
			ps.setString(4, ub.getAddres());
			int i = ps.executeUpdate();
			if(i<0)
			{
				return true;
			}
		} catch (Exception e) {
			 e.printStackTrace();
		}
		
		return false;
		
	}

}
