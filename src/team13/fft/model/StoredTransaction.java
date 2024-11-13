package team13.fft.model;
import java.time.LocalDate;

public class StoredTransaction extends Transaction
{
	private Buyer buyer;
	private Category category;
	private int points;
	private boolean isRepeated;
	
	public StoredTransaction(LocalDate date, String description, double value, boolean isCredit, Buyer buyer, Category category, int points, boolean isRepeated)
	{
		super(date,description,value,isCredit);
		this.buyer = buyer;
		this.category = category;
		this.points = points;
		this.isRepeated = isRepeated;
	}
	
	
	
}
