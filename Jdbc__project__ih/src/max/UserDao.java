package max;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class UserDao {
	
	public boolean insertUserData(UserBean ub){
		
		try {
			Connection conn = JdbcUtility.getConnection();
			PreparedStatement ps = conn.prepareStatement("insert into userData values(?,?,?,?) ");
			ps.setInt(1, ub.getId());
			ps.setString(2, ub.getName());
			ps.setString(3, ub.getEmail());
			ps.setString(4, ub.getPhone());
			int i = ps.executeUpdate();
			if(i>0){
				return true;
			}
			
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		return false;
		
	}
	


}
