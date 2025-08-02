package max;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class UserDAO {

	public boolean  insertData(User user){
		
		try {
			Connection connnn = ConUtility.getConnnn();
			PreparedStatement ps = connnn.prepareStatement("INSERT INTO userdata VALUES (?, ?, ?, ?)");			ps.setInt(1, user.getId());
			ps.setString(2, user.getName());
			ps.setString(3, user.getPhone());
			ps.setString(4, user.getAddress());
			int i = ps.executeUpdate();
			if(i>0)
				return true;
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		return false;
		
	}
}
