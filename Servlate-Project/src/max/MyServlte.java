package max;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/servlte")
public class MyServlte extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		String empid = request.getParameter("empid");
		String name = request.getParameter("name");
		String email = request.getParameter("email");
		String phone = request.getParameter("phone");
		String address = request.getParameter("address");
		String city = request.getParameter("city");
		String gender = request.getParameter("gender");
		String country = request.getParameter("country");
		String mess = MyServlte.saveEmpdata(empid, name, email, phone, address, city, gender, country);
		PrintWriter out = response.getWriter();
		out.println(mess);
		String ss = MyServlte.getUpdateById(empid);
		out.println(ss);

	}

	public static String saveEmpdata(String empid, String name, String email, String phone, String address, String city,
			String gender, String country) {
		Connection con = ConUtility.getConnnn();
		try {
			PreparedStatement ps = con.prepareStatement(
				    "INSERT INTO empcl  VALUES (?, ?, ?, ?, ?, ?, ?, ?)"
				);

			ps.setString(1, empid);
			ps.setString(2, name);
			ps.setString(3, email);
			ps.setString(4, phone);
			ps.setString(5, address);
			ps.setString(6, city);
			ps.setString(7, gender);
			ps.setString(8, country);
			int i = ps.executeUpdate();
			if (i > 0) {
				return "SuccessFully Insert Data in data Base";
			}

		} catch (SQLException e) {

			e.printStackTrace();
		}
		return "failed Plzz try again.....";

	}
          //view
	public static String getViewById(String empid) {
        Connection con = ConUtility.getConnnn();
        StringBuilder result = new StringBuilder();
        
        try {
            PreparedStatement ps = con.prepareStatement("SELECT * FROM empcl WHERE empid = ?");
            ps.setString(1, empid);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                result.append("<h2>Employee Details</h2>");
                result.append("<p>Emp ID: ").append(rs.getString("empid")).append("</p>");
                result.append("<p>Name: ").append(rs.getString("name")).append("</p>");
                result.append("<p>Email: ").append(rs.getString("email")).append("</p>");
                result.append("<p>Phone: ").append(rs.getString("phone")).append("</p>");
                result.append("<p>Address: ").append(rs.getString("address")).append("</p>");
                result.append("<p>City: ").append(rs.getString("city")).append("</p>");
                result.append("<p>Gender: ").append(rs.getString("gender")).append("</p>");
                result.append("<p>Country: ").append(rs.getString("country")).append("</p>");
            } else {
                result.append("<p>No employee found with ID: ").append(empid).append("</p>");
            }
        } catch (SQLException e) {
            e.printStackTrace();
            result.append("<p>Error fetching employee details.</p>");
        }

        return result.toString();
    }

	//update data
	public static String getUpdateById(String empid){
		try {
			Connection con = ConUtility.getConnnn();
		PreparedStatement ps = con.prepareStatement("UPDATE empcl SET name=?, email=?, phone=?, address=?, city=?, gender=?, country=? WHERE empid=?");

		ps.setString(1, empid);
		int j = ps.executeUpdate();
		if(j>0)
		{
			return"Succesfully update";
		}
		
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "Failed plzz try Again....";
		
		
	}
	/*
	//delete
	public static String getDeleteById(String empid)
	{
		
		
	}*/
	
}
