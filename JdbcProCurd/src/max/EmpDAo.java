package max;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class EmpDAo {

	public boolean insert(int id,String name,String add)
	{
		try {
			Connection con = ConUtility.getConnnn();
PreparedStatement ps = con.prepareStatement("insert into  emp values(?,?,?)");
		 ps.setInt(1, id);
		 ps.setString(2, name);
		 ps.setString(3, add);
		int i = ps.executeUpdate();
		if(i>0)
			return true;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return false;
	}
	public List<EmpBean> view()	
	{
		List<EmpBean> list = new ArrayList<EmpBean>();
		try {
			Connection con = ConUtility.getConnnn();
			PreparedStatement ps = con.prepareStatement("select * from emp");
			ResultSet rs = ps.executeQuery();
			 while(rs.next())
			 {
				 EmpBean empBean = new EmpBean();
				int i = rs.getInt(1);
				empBean.setId(i);
			       String n = rs.getString(2);
			       empBean.setName(n);
			       String ad = rs.getString(3);
			       empBean.setAdd(ad);
			       list.add(empBean);
			 }
			 
		} catch (Exception e) {
		 e.printStackTrace();
		}
		return list;
	}
	
	public EmpBean view(int id)	
	{
		EmpBean empBean = new EmpBean();
		try {
			Connection con = ConUtility.getConnnn();
			PreparedStatement ps = con.prepareStatement("select * from emp where id=?");
			ps.setInt(1, id);
			ResultSet rs = ps.executeQuery();
			 while(rs.next())
			 {
				 
				int i = rs.getInt(1);
				empBean.setId(i);
			       String n = rs.getString(2);
			       empBean.setName(n);
			       String ad = rs.getString(3);
			       empBean.setAdd(ad);
			       
			 }
			 
		} catch (Exception e) {
		 e.printStackTrace();
		}
		return empBean;
	}
	
}
