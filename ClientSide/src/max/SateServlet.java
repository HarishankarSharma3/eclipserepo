package max;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import maxi.StateDataProxy;
import read.ReadXML;
import read.State;

@WebServlet("/stateData")
public class SateServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
   
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	     PrintWriter out = response.getWriter();
		StateDataProxy stateDataProxy = new StateDataProxy();
		String xml = stateDataProxy.getStateDataByXml();
		System.out.println(xml);
		ReadXML readXML = new ReadXML();
		List<State> list = readXML.readXMLL(xml);
		request.setAttribute("lst", list);
		
		//out.println("SuccessFull Generated xml...");
		
		request.getRequestDispatcher("view.jsp").forward(request, response);;
	}

}
