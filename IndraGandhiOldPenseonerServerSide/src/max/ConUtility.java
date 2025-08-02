 package max;

import java.sql.Connection;
import java.sql.DriverManager;

public class ConUtility {
	private static Connection con;
	static {
		try {
			String url = "jdbc:postgresql://localhost:5432/postgres";
			Class.forName("org.postgresql.Driver");
			con = DriverManager.getConnection(url, "postgres", "13751010");

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public static Connection getConnection() {
		return con;
	}
}
