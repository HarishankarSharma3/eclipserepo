package fact;

public class FF {
	public int getFactorialWithOutLoop(int n)
	{
	     if(n==1)
			return 1;
		else
			return n*getFactorialWithOutLoop(n-1);
	}

public static void main(String[] args) {
	FF ff = new FF();
	int t=ff.getFactorialWithOutLoop(5);
	System.out.println(t);
}
}
