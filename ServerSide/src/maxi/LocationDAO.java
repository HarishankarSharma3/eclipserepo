package maxi;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class LocationDAO {
	
	public List<StateBean> getStateList()
	{
		List<StateBean> l=new ArrayList<StateBean>();
		try {
			Connection con = ConUtility.getConnnn();
			PreparedStatement ps = con.prepareStatement("select * from mst_state order by state_Name");
			ResultSet rs = ps.executeQuery();
			while(rs.next())
			{
				StateBean stBean = new StateBean();
				stBean.setStCode(rs.getInt(1));
				stBean.setShortName(rs.getString(2));
				stBean.setStName(rs.getString(3));
				l.add(stBean);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return l;
	}

}
