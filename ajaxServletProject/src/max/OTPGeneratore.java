package max;

import java.util.Random;

public class OTPGeneratore {
	public static  String generate()
	{
		StringBuffer sb = new StringBuffer();
		for(int i=0;i<=9;i++)
		{
			sb.append(new Random().nextInt(10));
		}
		return sb.toString().substring(4);
	}

}
