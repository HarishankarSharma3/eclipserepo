package max;

public abstract class BTax extends CTax{
	public String tax(int sal)
	{   int tax=0;
		int asal=sal*12;
		if(asal<=250000)
			tax=0;
		else if(asal>250000 && asal<=500000)
		{
			tax=((asal-250000)*5)/100;
		}
		else if(asal>500000 && asal<=1000000)
		{
			tax=25000+((asal-500000)*15)/100;
		}
		else if(asal>1000000 && asal<=2000000)
		{
			tax=125000+((asal-1000000)*25)/100;
		}
		return "BTAX "+tax;
	}
}
