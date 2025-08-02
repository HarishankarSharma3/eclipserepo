
package max;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class UserDao {
	//inser
	
	public boolean insertUserDeatil(UserBean ub)
	
	{
		try {

			Connection con = JdbcUtility.getConnection();
			PreparedStatement ps = con.prepareStatement("insert into userData22 values(?,?,?,?,?,?,?,?) ");
			ps.setInt(1, ub.getUserId());
			ps.setString(2, ub.getUserName());
			ps.setString(3, ub.getUserPhone());
			ps.setString(4, ub.getUserAdd());
			ps.setString(5, ub.getUserCity());
			ps.setString(6, ub.getQulification());
			ps.setString(7, ub.getUserEmail());
			ps.setString(8, ub.getUserPassword());
			int i = ps.executeUpdate();
			if(i>0){
				return true;
			}
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return false;

		
	}
	
	//update
	
	public boolean updateUserDetail(UserBean ub){
		
		try {
	        String sql = "UPDATE userdata22 SET \"userName\" = ?, \"userPhone\" = ?, \"userAdd\" = ?, \"userCity\" = ?, \"Qulification\" = ?, \"userEmail\" = ?, \"userPassword\" = ? WHERE \"userId\" = ?";
			Connection con = JdbcUtility.getConnection();
			PreparedStatement ps = con.prepareStatement(sql);
			ps.setString(1, ub.getUserName());
			ps.setString(2, ub.getUserPhone());
			ps.setString(3, ub.getUserAdd());
			ps.setString(4, ub.getUserCity());
			ps.setString(5, ub.getQulification());
			ps.setString(6, ub.getUserEmail());
			ps.setString(7, ub.getUserPassword());
		     ps.setInt(8, ub.getUserId());
			int i = ps.executeUpdate();
			if(i>0)
				return true;
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		
		return false;
		
	}
	
	
	//view
	
	public List<UserBean> viewUserDetail()
	{
		List<UserBean> l=new ArrayList<UserBean>();
		try {
			String sql="select * from userdata22";
			Connection con = JdbcUtility.getConnection();
			PreparedStatement ps = con.prepareStatement(sql);
			ResultSet rs = ps.executeQuery();
			while(rs.next())
			{
				UserBean ub = new UserBean();
			 int id = rs.getInt(1);
			 ub.setUserId(id);
			 String name = rs.getString(2);
			 ub.setUserName(name);
			 String phone = rs.getString(3);
			 ub.setUserPhone(phone);
			 String add = rs.getString(4);
			 ub.setUserAdd(add);
			 String city = rs.getString(5);
			 ub.setUserCity(city);
			 String qulification = rs.getString(6);
			 ub.setQulification(qulification);
			 String email = rs.getString(7);
			 ub.setUserEmail(email);
			 String pass = rs.getString(8);
			 ub.setUserPassword(pass);
			 l.add(ub);
			 
			 
			}
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return l;
		
	}
	

}
