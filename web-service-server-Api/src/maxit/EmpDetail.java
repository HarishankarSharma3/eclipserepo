package maxit;

import javax.ws.rs.POST;
import javax.ws.rs.Path;

import org.json.JSONException;
import org.json.JSONObject;

import com.sun.org.apache.regexp.internal.recompile;


@Path("detail")
public class EmpDetail {
	@POST
	@Path("emp")
	public String getEmpDetail(String emp)
	{
		try {
			JSONObject jobj = new JSONObject(emp);
			String fristname = jobj.getString("fristname");
			String lastname = jobj.getString("lastname");
			String email=jobj.getString("email");
			String mobile = jobj.getString("mobile");
			String address = jobj.getString("address");
			String branch=jobj.getString("branch");
			String year = jobj.getString("year");
			String percentage=jobj.getString("percentage");
			System.out.println("Response from Client Side"+fristname+" "+lastname+" "+email+" "+mobile+" "+address+" "+ branch+" "+year+" "+percentage);
			
			return "Happy!";
			
		} catch (JSONException e) {
			
			e.printStackTrace();
		}
		
		
		return "failled Plzz Try Again !";
		
		
		
	}

}
