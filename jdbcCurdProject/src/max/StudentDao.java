package max;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class StudentDao{
 public static boolean insertData(Student st){
		boolean f=false;
		try {
			Connection con = ConnecP.createConn();
			String sql="insert into your_tabl  values(?,?,?,?)";
			PreparedStatement ps = con.prepareStatement(sql);
			ps.setInt(1, st.getStudentId());
			ps.setString(2, st.getStudentName());
			ps.setString(3, st.getStudentPhone());
			ps.setString(4, st.getStudentCity());
			
			int i = ps.executeUpdate();
			f=true;
			
		} catch (Exception e) {
		 e.printStackTrace();
		}
		return f;
	}
}
