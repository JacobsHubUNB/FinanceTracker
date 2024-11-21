//Author: Sahand Allahviranlou
package team13.fft.model;
import java.time.LocalDate;

public class StoredTransaction extends Transaction
{
	private Buyer buyer;
	private Category category;
	private int points;
	private boolean isRepeated;
	
	public StoredTransaction(LocalDate date, String description, double value, boolean isCredit, int points, boolean isRepeated)
	{
		super(date,description,value,isCredit);
		this.points = points;
		this.isRepeated = isRepeated;
	}
	
	public void setBuyer(Buyer newBuyer)
	{
		buyer = newBuyer;
	}
	
	public String getBuyer()
	{
		return buyer.getId();
	}
	
	public void setCategory(Category newCategory)
	{
		category = newCategory;
	}
	
	public String getCategory()
	{
		return category.getLabel();
	}
	
	public void addPoints(int pointsIn)
	{
		points += pointsIn;
	}
	
	public int getPoints()
	{
		int temp = points;
		return temp;
	}
	
	public boolean getIsRepeated()
	{
		boolean temp = isRepeated;
		return temp;
	}
	
	//@Override
	public String toString()
	{
		return super.toString() + " | " + this.getBuyer();
	}
}
