package max;

public class Nubrprint {
	
	//switch
	
	public void switchhh(int n)
	{
		int j=n<=3?14:5;
		switch (j) {
		case 1:
			System.out.println(j);
			break;
		case 2:
			System.out.println(j);
			break;
		case 3:
			System.out.println(j);
			break;
		case 4:
			System.out.println(j);
			break;
		case 5:
			System.out.println(j);
			break;
		case 6:
			System.out.println(j);
			break;

		case 11:
			System.out.println(j);
			break;
		case 14:
			System.out.println(j);
			break;
		default:
			System.out.println("Not Found");
			break;
		}
	}
	
	
	
	//elseIf
	public void elseIf(int n)
	{
		if(n==3)
		{
			System.out.println(n);
		}
		
		if(n==12)
		{
			System.out.println(n);
		}
		if(n==74)
		{
			System.out.println(n);
		}
		if(n==3)
		{
			System.out.println(n);
		}
		if(n==34)
		{
			System.out.println(n);
		}
		if(n==45)
		{
			System.out.println(n);
		}
		else{
			System.out.println("Not found");
		}
	}
	
	
	//swip
	
	public void swap(int a, int b){
		a=a+b;
		b=a-b;
		a=a-b;
		System.out.println(a+""+b);
		
		
	}
	
	//table
	public void table(int n){
		for(int i=1;i<=10;i++)
		{
			int p=n*i;
			System.out.println(p);
		}
		
		
	}
	
	//without for loop table
	
	public void tableWithOutLoop(int n, int h){
		if(h<=10){
		System.out.println(n*h);
		tableWithOutLoop(n,h+1);
		}
	}
	
	public void m1()
	{
		for(int i=1;i<=10;i++)
		{
			System.out.println(i);
		}
		
	}

	// with out for loop
	public void m2(int a)
	{
		System.out.println("With out for loop");
		if(a<=10){
		System.out.println(a);
		m2(a+1);
		}
	}
	
	public static void main(String[] args) {
		Nubrprint nubr = new Nubrprint();
		//nubr.m1();
		//nubr.m2(1);
		//nubr.table(2);
		//nubr.tableWithOutLoop(3, 1);
	  
	     //nubr.swap(23, 98);
		//nubr.elseIf(3);
		nubr.switchhh(11);
	
	}
}
