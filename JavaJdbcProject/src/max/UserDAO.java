package max;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class UserDAO {
	
	public boolean insertData(UserBean ub)
	{
		try {
			Connection con = JdbcUtility.getConnection();
			PreparedStatement ps = con.prepareStatement("insert into  ur values(?,?,?,?)");
		ps.setInt(1, ub.getId());
		ps.setString(2, ub.getName());
		ps.setString(3, ub.getPhone());
		ps.setString(4, ub.getAddress());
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

}
