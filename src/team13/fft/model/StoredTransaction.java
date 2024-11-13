package team13.fft.model;
import java.time.LocalDate;

public class StoredTransaction extends Transaction
{
	private Buyer buyer;
	
	public StoredTransaction(LocalDate date, String description, double value, boolean isCredit, Buyer buyer)
	{
		super(date,description,value,isCredit);
		this.buyer = buyer;
	}
	
	
}
