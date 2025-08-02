package max;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class ViewCl {
	public static void main(String[] args) {

		public static void getUserdata() throws SQLException{
			
			   String sql = "SELECT * FROM users";
			   Connection con = JdbcUtility.getConnection();
			   PreparedStatement ps = con.prepareStatement(sql);
			   ResultSet rs = ps.executeQuery();
			   while(rs.next())
			   {
				   System.out.println("ID: " + rs.getInt("id") + ", Name: " + rs.getString("name") +
	                       ", Email: " + rs.getString("email")+", Phone: " + rs.getString("phone"));
				   
			   }
		}}}

