package maxit;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
;

public class DAOLayer {


	 public  List<EmpBean> getEmpList()
	 {
		 List<EmpBean> l=new ArrayList<EmpBean>();
		 Connection con = ConUtility.getConnnn();
		 try {
			PreparedStatement ps = con.prepareStatement("select * from emp_mst");
			ResultSet rs = ps.executeQuery();
			while(rs.next())
			{ 
				EmpBean empBean = new EmpBean();
				empBean.setFirstname(rs.getString(1));
				empBean.setLastname(rs.getString(2));
				empBean.setEmail(rs.getString(3));
				empBean.setMobile(rs.getString(4));
				empBean.setAddress(rs.getString(5));
				empBean.setBranch(rs.getString(6));
				empBean.setYear(rs.getString(7));
				empBean.setPercentage(rs.getString(8));
				l.add(empBean);	
			}
			
		} catch (SQLException e) {
			
			e.printStackTrace();
		}
		return l;
	 }
	
	
		
		/*public boolean insertState(EmpBean empBean) {
		    boolean isInserted = false;
		    try {
		        Connection con = ConUtility.getConnnn();
		        PreparedStatement ps = con.prepareStatement("INSERT INTO emp_mst (firstname, lastname, email,mobile,address,branch,year,percentage) VALUES (?,?,?, ?,?,?,?,?)");

		       ps.setString(1, empBean.getFirstname());
		       ps.setString(2, empBean.getLastname());
		       ps.setString(3, empBean.getEmail());
		       ps.setString(4, empBean.getMobile());
		       ps.setString(5, empBean.getAddress());
		       ps.setString(6, empBean.getBranch());
		       ps.setString(7, empBean.getYear());
		       ps.setString(8, empBean.getPercentage());
		        int i = ps.executeUpdate();
		        if (i > 0) {
		            isInserted = true;
		        }
		    } catch (Exception e) {
		        e.printStackTrace();
		    }
		    return isInserted;
		}*/

		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	
}
