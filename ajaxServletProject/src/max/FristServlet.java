package max;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/ok")
public class FristServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		PrintWriter out = response.getWriter();
		String mob = request.getParameter("mob");
		
		if (mob.length() == 10) {
			String otp = OTPGeneratore.generate();
			
			out.println(otp);
		} else {
			out.println("Worng");
		}

		// request.getRequestDispatcher("index.html").include(request,
		// response);
	}
}
