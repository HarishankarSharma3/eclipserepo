package set;

public class Emp  implements Comparable<Emp>{
int id;
String name;
public int getId() {
	return id;
}
public void setId(int id) {
	this.id = id;
}
public String getName() {
	return name;
}
public void setName(String name) {
	this.name = name;
}

public int hashCode() {
	
	return 1;
}
public boolean equals(Object obj) {
	Emp e = (Emp)obj;
	
	return name.equals(e.getName());
}
@Override
public int compareTo(Emp e) {

	//return name.compareTo(e.getName());
	if(id==e.getId())
		return 0;
	else if(id>e.getId())
		return 1;
	return -1;
	
}


}
