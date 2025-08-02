package read;

import java.util.List;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;

@XmlRootElement(name="all_state")
@XmlAccessorType(XmlAccessType.FIELD)
public class StateClass {
	@XmlElement(name="state")
	List<State> list;

	public List<State> getList() {
		return list;
	}

	public void setList(List<State> list) {
		this.list = list;
	}
	
	

}
