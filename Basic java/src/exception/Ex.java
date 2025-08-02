package exception;

public class Ex {
	
	public void add(int a, int b)
	{
		System.out.println(a+b);
		
	}

	public void div(int a, int b)
	{
		System.out.println("Div--"+a/b);
	}
	public void mul(int a, int b)
	{
		System.out.println("mul--"+a*b);
	}

	public static void main(String[] args) {
		Ex ex = new Ex();
		ex.add(12, 23);
		ex.div(12, 9);
		ex.mul(21, 2);
		
	}
	
}
