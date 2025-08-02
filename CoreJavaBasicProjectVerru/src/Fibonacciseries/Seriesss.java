package Fibonacciseries;

public class Seriesss {
	
	public void sesss(int n) {
		int a = 0;
		int b = 1;
		System.out.println(a);
		System.out.println(b);
		
		for (int i = 1; i <= n - 2; i++) {
			int c = a + b;
			System.out.println(c);
			a = b;
			b = c;
		}
	}

	//withOutloop
	  public void printFibonacci(int a, int b, int n) {
        if (n == 0) {
            return;
        }
        System.out.println(a);
        printFibonacci(b, a + b, n - 1);
    }
	public static void main(String[] args) {
		Seriesss sss = new Seriesss();
		//sss.sesss(10);
		sss.printFibonacci(0, 1, 10);
	}
}

