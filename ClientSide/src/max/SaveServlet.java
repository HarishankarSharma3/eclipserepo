package max;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/save")
public class SaveServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		PrintWriter out = response.getWriter();
		String[] stCode = request.getParameterValues("stCode");
		String[] stName = request.getParameterValues("stName");
		String[] shortName = request.getParameterValues("shortName");

		for (String p : stName) { System.out.println(p); }
		 

		Connection con = ConUtility.getConnnn();
		try {

			PreparedStatement ps = 
			con.prepareStatement("insert into mst_state_new values(?,?,?)");
			for (int i = 0; i < stCode.length; )

			{
				ps.setString(1, stCode[i]);
				ps.setString(2, stName[i]);
				ps.setString(3, shortName[i]);
				

				ps.addBatch();
				i++;
			}
			ps.executeBatch();

		} catch (SQLException e) {

			e.printStackTrace();
		}

	}

}
