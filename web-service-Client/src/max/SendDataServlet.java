package max;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.json.JSONObject;

import com.sun.jersey.api.client.Client;
import com.sun.jersey.api.client.ClientResponse;
import com.sun.jersey.api.client.WebResource;

@WebServlet("/saveData")
public class SendDataServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
   
	protected void doPost(HttpServletRequest request, 
	HttpServletResponse response) throws ServletException,IOException {
		

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();
        String firstname = request.getParameter("firstname");
        String lastname = request.getParameter("lastname");
        String email = request.getParameter("email");
        String mobile = request.getParameter("mobile");
        String address = request.getParameter("address");
        String branch = request.getParameter("branch");
        String year = request.getParameter("year");
        String percentage = request.getParameter("percentage");
       
      JSONObject jobj = new  JSONObject();
		try {
			jobj.put("firstname", firstname);
			jobj.put("lastname", lastname);
			jobj.put("email", email);
			jobj.put("mobile", mobile);
			jobj.put("address", address);
			jobj.put("branch", branch);
			jobj.put("year", year);
			jobj.put("percentage", percentage);
			String json = jobj.toString();
			 String url = "http://localhost:8804/web-service-Client/modi/detail/emp/";
			 Client client = Client.create();
	            WebResource wr = client.resource(url);
	            ClientResponse cr = wr.accept("application/json").post(ClientResponse.class,json);


	            // Check for successful response
	            if (cr.getStatus() != 200) {
	                out.println("Failed: HTTP error code : " + cr.getStatus());
	                return;
	            }

	            String result = cr.getEntity(String.class);
	            out.println("Successful: " + result);

	        } catch (Exception e) {
	            e.printStackTrace();
	            out.println("Error: " + e.getMessage());
	        }
	    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.getWriter()
        .println("GET method not supported for this endpoint.");
    }
		
		
		
	}   