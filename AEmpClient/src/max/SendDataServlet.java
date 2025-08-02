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

@WebServlet("/save")
public class SendDataServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        String name = request.getParameter("name");
        String phone = request.getParameter("phone");
        String address = request.getParameter("address");
        String city = request.getParameter("city");

        JSONObject j = new JSONObject();

        try {
            j.put("name", name);
            j.put("phone", phone);
            j.put("address", address);
            j.put("city", city);

            String json = j.toString();
            String url = "http://localhost:8804/restServerApi/modi/detail/emp";

            Client client = Client.create();
            WebResource wr = client.resource(url);
            ClientResponse cr = wr.accept("application/json").post(ClientResponse.class, json);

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
