package maxi;

public class FactorialMPL implements Faqctorial {

	@Override
	public String getFactorial(int n) {
	int f=1;
	if(n==1 || n==0)
		
		return "Result Is"+f;
	else
	{
		
		for(int i=n;i>=1; i--)
		{
			f=f*i;
		}
		return "Result Is"+f;
	}
		
	}
}
	

