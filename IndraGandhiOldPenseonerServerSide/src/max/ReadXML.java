package max;

import java.io.StringReader;

import javax.xml.bind.JAXBContext;
import javax.xml.bind.Unmarshaller;

import xmlread.ClientClass;

public class ReadXML {

	public void getXML(String xml)
	{
		try {
		JAXBContext jc = JAXBContext.newInstance(ClientClass.class);
		Unmarshaller um = jc.createUnmarshaller();
		StringReader sr = new StringReader(xml);
		Object h = um.unmarshal(sr);
		ClientClass t=(ClientClass)h;
		 String name = t.getName();
		 String adhar = t.getAdhar();
		 String dob = t.getDob();
		 String gender = t.getGender();
		 String type = t.getType();
		 int age=UtilityDate.getAge(dob);
		 
		 ClientClass c = new ClientClass();
		 c.setName(name);
		 c.setAdhar(adhar);
		 c.setDob(dob);
		 c.setGender(gender);
		 c.setType(type);
		 c.setAge(age);
		 ClientBO cbo = new ClientBO();
		 
		 if(cbo.isApplicable(c)){
			 System.out.println("Done");
			 
		 }
		 else{
			 System.out.println("Failed");
		 }
		
	} catch (Exception e) {
		e.printStackTrace();
	}
	

		//System.out.println("XML Received "+xml);
		//return xml;
		
	}
	
}
