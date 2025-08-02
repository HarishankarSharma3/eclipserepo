package max;

import java.sql.DriverManager;

public class Utility {
 static{
	 try {
		Class.forName("");
		DriverManager.getConnection("");
		 
	} catch (Exception e) {
		// TODO: handle exception
	}
 }
}
