package max;

import java.sql.Connection;

import java.sql.PreparedStatement;
import java.sql.SQLException;



public class UserDAO {
	
	public void insertUser(User user) throws SQLException {
		try{
		Connection con = ConUtility.getConnection();
		PreparedStatement ps = con.prepareStatement("INSERT INTO management  (name, email, mobile,dob) VALUES  (?, ?, ?,?); ");
		// try-with-resource statement will auto close the connection.
	
			ps.setString(1, user.getName());
			ps.setString(2, user.getEmail());
			ps.setString(3, user.getMobile());
			ps.setString(4, user.getDob());
			System.out.println(ps);
			ps.executeUpdate();
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
}
