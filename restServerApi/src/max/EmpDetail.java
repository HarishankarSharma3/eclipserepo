package max;

import javax.ws.rs.POST;
import javax.ws.rs.Path;

import org.json.JSONException;
import org.json.JSONObject;

@Path("detail")
public class EmpDetail {

	@POST
	@Path("emp")
	public String getEmpDetail(String emp) {
		try {
			JSONObject j = new JSONObject(emp);
			String name = j.getString("name");
			String phone = j.getString("phone");
			String address = j.getString("address");
			String city = j.getString("city");
System.out.println("Response from Client Side"+name+" "+phone+" "+address+" "+city);
			return "Happy!";
			
		} catch (JSONException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		return "failled Plzz Try Again !";

	}

}
