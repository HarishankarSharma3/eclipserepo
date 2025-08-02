package max;

import java.sql.Connection;
import java.sql.DriverManager;

public class JdbcUtility {
	private JdbcUtility(){}
	private static Connection con;
	static{
		try {
			String url="jdbc:postgresql://localhost:5432/registationDB";
			Class.forName("org.postgresql.Driver");
 con = DriverManager.getConnection(url, "postgres", "137510");
 
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	public static Connection getConnection()
	{
		return con;
	}

}
