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
import xml.GenerateXML;
import xml.LocationDAO;
import xml.StateBean;
import xml.XMLClass;

@WebServlet("/SendData")
public class SendServletXml extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
   
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	
	PrintWriter out = response.getWriter();
	
	LocationDAO locationDao = new LocationDAO();
	List<StateBean> list = locationDao.getStateList();
XMLClass xmlclass = new XMLClass();
xmlclass.setList(list);
	
	GenerateXML generateXml = new GenerateXML();
	String xml = generateXml.generateXML(xmlclass);
	StateDataProxy stateDataProxy = new StateDataProxy();
	
	String result = stateDataProxy.allIndiaData(xml);
	
	
	out.println("Send Xml On Server ....."+result);
	
	}
}
