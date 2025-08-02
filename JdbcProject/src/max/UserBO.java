package max;

import java.util.Random;

public class UserBO {
public String getUserDetail(UserBean ub)
	{
		UserDTO udto=new UserDTO();
		String n = ub.getName();
		n=n.substring(0, 1).toUpperCase()+n.substring(1).toLowerCase();
		udto.setName(n);
		udto.setUid(ub.getUid());
		udto.setPhone(ub.getPhone().substring(2));
udto.setCountry(CountryClass.getCountryNameByCode(ub.getPhone().substring(0, 2)));
		udto.setRid(rid());
		return new UserDAO().insertData(udto);
		
	}

private String rid()
{   
	StringBuffer sb = new StringBuffer();
	for(int i=0; i<=10;i++)
	{
		sb.append(new Random().nextInt(10));
	}
	return sb.toString().substring(0, 4)+"XXXXX"+sb.substring(7);
}

public   String getUpdateRid()
{
  return rid();	

}
}
