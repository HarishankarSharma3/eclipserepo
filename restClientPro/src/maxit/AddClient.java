package maxit;

import com.sun.jersey.api.client.Client;
import com.sun.jersey.api.client.ClientResponse;
import com.sun.jersey.api.client.WebResource;

public class AddClient {
	
	public void service(int x,int y)
	{
		try {
			String url="http://localhost:8804/restServerPro/ser/sum?a="+x+"&b="+y+"";
			Client client = Client.create();
			WebResource wr = client.resource(url);
			ClientResponse cr = wr.accept("/application/text").post(ClientResponse.class);
			String result = cr.getEntity(String.class);
			System.out.println(result);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
public static void main(String[] args) {
	AddClient addClient = new AddClient();
	addClient.service(4, 7);
	
	
}
}
