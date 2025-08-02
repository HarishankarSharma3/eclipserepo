package max;

import java.util.HashMap;
import java.util.Map;

public class CountryClass {

	public static String getCountryNameByCode(String code)
	{
		Map<String,String>  m=new HashMap<String, String>();
		m.put("91", "india");
		m.put("92", "Pakishtan");
		m.put("93", "Bangladesh");
		return (String)m.get(code);
	}
	
}
