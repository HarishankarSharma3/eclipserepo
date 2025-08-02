package LoopExmple;

public class LoopEx {
	public static void main(String[] args) {

		for(int i=1;i<=10;i++)
		{
			System.out.println(i);
		}
		
		
		System.out.println("nnnnnnnn");
		
		for(int i=10;i>0;i--)
		{
			System.out.println(i);
		}
		int j=200;
		while(j<=210){
			System.out.println(j);
			j++;
		}
		System.out.println("-------");
		
		int nums[]={12,4,3,77,5,};
		for(int x:nums)
		{
			System.out.println(x);
		}
	}

}
