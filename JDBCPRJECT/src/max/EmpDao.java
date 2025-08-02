package max;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class EmpDao {
	
	 public boolean insertEmpData(EmpBean eB){
		 
		 try {
			
			 Connection connnn = ConUtility.getConnnn();
			 PreparedStatement ps = connnn.prepareStatement("insert into emp_data values(?,?,?,?,?)");
			 
			 ps.setInt(1, eB.getId());
			 ps.setString(2, eB.getName());
			 ps.setString(3, eB.getPhone());
			 ps.setString(4, eB.getCity());
			 ps.setString(5, eB.getAbout());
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
