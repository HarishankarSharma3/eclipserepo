package max;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ConUtility {
	private static Connection con;
	static
	{
		try {
			String url="jdbc:postgresql://localhost:5432/harry";
			Class.forName("org.postgresql.Driver");
 con = DriverManager.getConnection(url, "postgres", "137510");
 
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	public static  Connection getConnnn()
	{
		return con;
	}
	public static String getDateTime()
	{
		DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyy/MM/dd HH:mm:ss");  
		   LocalDateTime now = LocalDateTime.now();  
		   String date = dtf.format(now);
		return date;
	}
	
	public static int getupdateId(Connection con,String uid)
	{
		try {
			PreparedStatement ps = con.prepareStatement("select max(updateflag)as updateflag from usrnew where uid= ?");
			ps.setString(1, uid);
			ResultSet rs = ps.executeQuery();
			while(rs.next())
			{
				int uf = rs.getInt("updateflag");
				return uf+1;
				
			}
			
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return 0;
		
	}
	
}
