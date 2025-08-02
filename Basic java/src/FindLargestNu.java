
public class FindLargestNu {
	public static void main(String[] args) {
		
		int [] numbers={47,36,78,8,30,25,789,25552};
		int max=numbers[0];
		for(int i=1;i<numbers.length;i++)
		{
			if(numbers[i]>max){
				max=numbers[i];
			}
		}
		System.out.println("Largest number of:-"+max);
		
	}

}
