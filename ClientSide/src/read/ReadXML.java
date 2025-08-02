package read;

import java.io.StringReader;
import java.util.List;

import javax.xml.bind.JAXBContext;
import javax.xml.bind.Unmarshaller;

public class ReadXML {

	public List<State> readXMLL(String xml)
	{
		try {
		JAXBContext jc = JAXBContext.newInstance(StateClass.class);
		Unmarshaller cm = jc.createUnmarshaller();
		StringReader sr = new StringReader(xml);
		Object t = cm.unmarshal(sr);
		
		StateClass st = (StateClass)t;
		List<State> list = st.getList();
		
		return list;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}
}
