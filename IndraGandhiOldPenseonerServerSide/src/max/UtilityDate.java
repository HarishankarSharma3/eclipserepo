package max;

import java.time.LocalDate;
import java.time.Period;

public class UtilityDate {
	public static int getAge(String dob)
	{
	LocalDate oldDate = LocalDate.parse(dob);
	LocalDate curDate = LocalDate.now();
	if((oldDate != null) &&(curDate !=null))
	{
	 return  Period.between(oldDate, curDate).getYears();
	}
	else
	{
		return 0;
	}
	
	}

}
