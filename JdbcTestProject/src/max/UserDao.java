package max;
import java.sql.Connection;
import java.sql.PreparedStatement;
public class UserDao {
    
    public boolean insertData(User ub) {
        try {
            Connection connnn = ConUtility.getConnnn();
            // Use double quotes around "user" since it's a reserved keyword in PostgreSQL
            PreparedStatement ps = connnn.prepareStatement("insert into users values(?,?,?,?)");
            ps.setInt(1, ub.getId());
            ps.setString(2, ub.getName());
            ps.setString(3, ub.getAddress());
            ps.setString(4, ub.getPhone());
            int i = ps.executeUpdate();
            if(i>0){
                return true;
            }
            
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        return false;
    }
}