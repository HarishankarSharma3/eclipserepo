package max;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class UserDAO {
	public boolean update(String uid, String name, String phone) {
		Connection con = ConUtility.getConnnn();
		try {
			con.setAutoCommit(false);
			UserDTO udto = new UserDTO();
			PreparedStatement ps = con.prepareStatement("select * from usrnew where uid=? and updateflag=? ");
			ps.setString(1, uid);
			ps.setInt(2, 0);
			ResultSet rs = ps.executeQuery();
			while (rs.next()) {
				udto.setRid(rs.getString("rid"));
				udto.setUid(rs.getString("uid"));
				udto.setName(rs.getString("name"));
				udto.setPhone(rs.getString("phone"));
				String country = rs.getString("country");
				udto.setCountry(country == null ? "World" : country);

			}

			ps = con.prepareStatement("update usrnew set name = ?, phone= ? where uid=? and updateflag=? ");
			ps.setString(1, name);
			ps.setString(2, phone);
			ps.setString(3, uid);
			ps.setInt(4, 0);
			int i = ps.executeUpdate();
			if (i > 0)

			{
				ps = con.prepareStatement("insert into usrnew values(?,?,?,?,?,?,?)");
				ps.setString(1, new UserBO().getUpdateRid());
				ps.setString(2, udto.getUid());
				ps.setString(4, udto.getPhone());
				ps.setString(3, udto.getName());
				ps.setString(5, udto.getCountry());
				ps.setInt(6, ConUtility.getupdateId(con, uid));
				ps.setString(7, ConUtility.getDateTime());
				int j = ps.executeUpdate();
				if (j > 0)
					con.commit();
				return true;
			} else {

				con.rollback();
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return false;
	}

	public String insertData(UserDTO udto) {

		try {
			Connection con = ConUtility.getConnnn();
			PreparedStatement ps = con.prepareStatement("insert into usrnew values(?,?,?,?,?,?,?)");
			ps.setString(1, udto.getRid());
			ps.setString(2, udto.getUid());
			ps.setString(3, udto.getName());
			ps.setString(4, udto.getPhone());
			ps.setString(5, udto.getCountry());
			ps.setInt(6, 0);
			ps.setString(7, ConUtility.getDateTime());
			int i = ps.executeUpdate();
			if (i > 0)
				return "Data insert into database";

		} catch (Exception e) {
			e.printStackTrace();
		}

		return "Errorr plzz try again";
	}

	public List<UserDTO>  viewDetail(String uid) {
	List<UserDTO> list = new ArrayList<UserDTO>();
		
		
		Connection con = ConUtility.getConnnn();
		try {
			
			PreparedStatement ps = con.prepareStatement("select * from usrnew where uid like ? order by updateflag");
			ps.setString(1, uid+"%");
			ResultSet rs = ps.executeQuery();
			while (rs.next()) {
				UserDTO udto = new UserDTO();
				String rid = rs.getString("rid");
				String ud = rs.getString("uid");
				String name = rs.getString("name");
				String phone = rs.getString("phone");
				String country = rs.getString("country");
				udto.setCountry(country == null ? "World" : country);
				udto.setUflag(" "+rs.getInt("updateflag"));
				udto.setDateTime(rs.getString("modfydate"));
				udto.setRid(rid);
				udto.setUid(ud);
				udto.setName(name);
				udto.setPhone(phone);
				list.add(udto);

			}

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			try {
				con.close();
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}
		return list;
	}

	public List<UserDTO> viewDetail() {
		List<UserDTO> l = new ArrayList<UserDTO>();
		try {
			Connection con = ConUtility.getConnnn();
			PreparedStatement ps = con.prepareStatement("select * from usrnew where updateflag =?");
			ps.setInt(1, 0);
			ResultSet rs = ps.executeQuery();
			while (rs.next()) {
				UserDTO udto = new UserDTO();
				String rid = rs.getString("rid");
				String uid = rs.getString("uid");
				String name = rs.getString("name");
				String phone = rs.getString("phone");
				String country = rs.getString("country");
				udto.setCountry(country == null ? "World" : country);
				udto.setRid(rid);
				udto.setUid(uid);
				udto.setName(name);
				udto.setPhone(phone);

				l.add(udto);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return l;
	}

}