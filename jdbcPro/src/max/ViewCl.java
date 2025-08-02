package max;

import java.sql.Connection;

public class ViewCl {
	public void viewTable()
	{
		try {
			ConUtility con = new ConUtility();
			Connection connn = con.getConnnn();
			connn.prepareStatement("select * from")
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		
	}

}
