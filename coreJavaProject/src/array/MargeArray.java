package array;


import java.util.Arrays;
import java.util.stream.IntStream;

public class MargeArray {
	public static void main(String[] args) {
		int [] a={1,3,4,7,8};
		int [] b={5,6,9,2,10};
		
/*		int[] marge = new int[a.length+b.length];
		System.arraycopy(a, 0, marge, 0, a.length);
		System.arraycopy(b, 0, marge, a.length, b.length);
		*/
		int[] marge =IntStream.concat(Arrays.stream(a)
				     , Arrays.stream(b)).toArray();
		Arrays.sort(marge);
		System.out.println(Arrays.toString(marge));
		
		
	}

}
