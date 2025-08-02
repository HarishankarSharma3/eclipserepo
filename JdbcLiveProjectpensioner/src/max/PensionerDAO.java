
package max;

public class PensionerDAO {
public void getPenData(PensionerDTO pdto)
{
	System.out.println("PDAO "+pdto.getAge()+" "+pdto.getAmount()+" "+pdto.getName()+" "+pdto.getCdate()+" "+pdto.getStatus()+" "+pdto.getType());
}
}
