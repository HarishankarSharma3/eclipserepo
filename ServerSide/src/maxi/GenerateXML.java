package maxi;

import java.io.StringWriter;

import javax.xml.bind.JAXBContext;
import javax.xml.bind.Marshaller;

public class GenerateXML {
	public String generateXML(XMLClass xmlClass) {
		try {
			JAXBContext jc = JAXBContext.newInstance(XMLClass.class);
			Marshaller ms = jc.createMarshaller();
			StringWriter sw = new StringWriter();
			ms.marshal(xmlClass, sw);
			return sw.toString();
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}

}
