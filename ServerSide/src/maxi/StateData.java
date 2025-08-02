package maxi;

import java.util.List;

public class StateData {


	public String allIndiaData(String xml)
	
	{
		System.out.println("Server...." + xml);
		
		return "Successfull........";
	}
	
	
	
	
	
	public String getStateDataByXml()
	{
      LocationDAO loctionDAO = new LocationDAO();
      List<StateBean> list = loctionDAO.getStateList();
     XMLClass xmlClass = new XMLClass();
     xmlClass.setList(list);
    GenerateXML rateXml = new  GenerateXML();
   String xml = rateXml.generateXML(xmlClass);
   System.out.println("generate "+xml);
     return xml;
		
	}
}
