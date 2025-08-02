package max;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import com.sun.jersey.api.client.Client;
import com.sun.jersey.api.client.ClientResponse;
import com.sun.jersey.api.client.WebResource;

public class Cl {

	/*public static String call(int a,int b) {
		try {
			String url="http://localhost:8804/restServerApi/modi/rh/state";
			//String url="http://localhost:8804/restServerApi/modi/rh/add?n1="+a+"&n2="+b+"";
			Client client = Client.create();
			WebResource wr = client.resource(url);
			ClientResponse cr = wr.accept("test/application").post(ClientResponse.class);
			String result = cr.getEntity(String.class);
			return result;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}

	public static void main(String[] args) {
		String t = Cl.call(45, 56);
		System.out.println(t);

	}
*/
	
	public static String call() {
		try {
			String url="http://localhost:8804/restServerApi/modi/rh/state/";
			//String url="http://localhost:8804/restServerApi/modi/rh/add?n1="+a+"&n2="+b+"";
			Client client = Client.create();
			WebResource wr = client.resource(url);
			ClientResponse cr = wr.accept("test/application").post(ClientResponse.class);
			String result = cr.getEntity(String.class);
			return result;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}

	public static void main(String[] args) throws JSONException {
		String t = Cl.call();
		//System.out.println(t);
	//	read to array
		JSONArray ja = new JSONArray(t);
	     for(int i=0;i<ja.length();i++)
	     {
	    	 JSONObject p = ja.getJSONObject(i);
	    	 System.out.println(p.getString("stCode")+" "+p.getString("stName")+" "+p.getString("shortName"));
	    	
	     }

	}

	
	
	
	
}
