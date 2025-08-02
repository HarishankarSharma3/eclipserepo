package max;

import java.sql.Connection;
import java.sql.DriverManager;

public class ConnecP {
	static Connection con;
	
	public static Connection createConn()
	{
		try {
			Class.forName("org.postgresql.Driver");
		
			String user="postgres";
			String password="137510";
			String url="jdbc:postgresql://localhost:5432/Shankar";
			con=DriverManager.getConnection(url,user,password);
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return con;
	}

}
