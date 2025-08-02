package max;

import java.util.List;

import javax.ws.rs.POST;
import javax.ws.rs.Path;
import javax.ws.rs.QueryParam;

import com.google.gson.Gson;

@Path("rh")
public class RequestHandlerApi {
	
	@POST
	@Path("state")
	public String getStateList()
	{
		
		LocationDAO locationDAO = new LocationDAO();
		List<StateBean> list = locationDAO.getStateList();
		Gson gson = new Gson();
	     // convert your list to json
	     String slist = gson.toJson(list);
		
		
		return slist;
		
		
	}

	@POST
	@Path("add")
	public String addition(@QueryParam("n1")int n1,@QueryParam("n2")int n2)
	{
	//http://localhost:8804/restServerApi/modi/rh/add?n1=78&n2=65
		int n=n1+n2;
		return "Add "+ n;
	}
	@POST
	@Path("ok")
	public String hello(String s){
	//http://localhost:8804/restServerApi/modi/rh/ok
		return s.toUpperCase();
	}
	@POST
	@Path("done")
	public String harry(@QueryParam("s  ")String s){
	//http://localhost:8804/restServerApi/modi/rh/done
		return "Mr"+s.toUpperCase();
	}


}
