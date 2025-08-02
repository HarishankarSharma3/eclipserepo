package xml;

import java.io.StringWriter;

import javax.xml.bind.JAXBContext;
import javax.xml.bind.Marshaller;
import servletpages.User;

public class Generatexml {
	public String generateXML(User user){
		try {
			JAXBContext jc = JAXBContext.newInstance(User.class);
			Marshaller m = jc.createMarshaller();
			StringWriter sw = new StringWriter();
			m.marshal(user, sw);
			String xml = sw.toString();
			return xml;
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;}

}
