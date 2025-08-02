package maxit;

import java.util.List;

import javax.ws.rs.POST;
import javax.ws.rs.Path;

import com.google.gson.Gson;

@Path("rh")
public class RequestHandlerApi {
	@POST
	@Path("detail")
	public String getEmpDetail()
	{
		DAOLayer daoLayer = new DAOLayer();
		List<EmpBean> list = daoLayer.getEmpList();
		Gson gson = new Gson();
	     // convert your list to json
	     String slist = gson.toJson(list);
		
		
		return slist;
		
		
	}
	

}
