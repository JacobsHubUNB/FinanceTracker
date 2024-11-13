package team13.fft.model;
import java.time.LocalDate;

public class StoredTransaction extends Transaction
{
	private int points;
	private boolean isRepeated;
	
	public StoredTransaction(LocalDate date, String description, double value, boolean isCredit, Buyer buyer, Category category, int points, boolean isRepeated)
	{
		super(date,description,value,isCredit);
		this.points = points;
		this.isRepeated = isRepeated;
	}
	
	
	
}
