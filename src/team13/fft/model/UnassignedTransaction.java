//Author: Sinethemba Mdluli 
package team13.fft.model;
import java.time.LocalDate;


public class UnassignedTransaction  extends Transaction{
	private Category category;
	private int points;

	public UnassignedTransaction(LocalDate date, String description, double value, boolean isCredit) {
		super( date, description,  value, isCredit);
	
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
	

}
