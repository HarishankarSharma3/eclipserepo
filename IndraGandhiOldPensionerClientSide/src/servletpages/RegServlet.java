package servletpages;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import max.ReadXMLProxy;
import xml.Generatexml;

@WebServlet("/regservlet")
public class RegServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String name = request.getParameter("name");
		String adhar = request.getParameter("adhar");
		String dob = request.getParameter("dob");
		String gender = request.getParameter("gender");
		String type = request.getParameter("type");
	
		User user = new User();
		user.setName(name);
		user.setAdhar(adhar);
		user.setDob(dob);
		user.setGender(gender);
		user.setType(type);
		
		Generatexml gxml = new Generatexml();
		String xml = gxml.generateXML(user);
			
		ReadXMLProxy d = new ReadXMLProxy();
		d.getXML(xml);
		  // Set a success message in request scope
        request.setAttribute("message", "✅ Registration successful! Welcome, " + name);
        request.getRequestDispatcher("index.jsp").forward(request, response);
		
	}

}
