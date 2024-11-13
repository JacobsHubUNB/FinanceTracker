//Author: Sahand Allahviranlou
package team13.fft.model;
import java.time.LocalDate;

public abstract class Transaction {
	private LocalDate date;
	private String description;
	private double value;
	private boolean isCredit;
	
	public Transaction(LocalDate date, String description, double value, boolean isCredit)
	{
		this.date = date;
		this.description = description;
		this.value = value;
		this.isCredit = isCredit;
	}
	
	//@Override
	public String toString()
	{
		String valueType = "Credit";
		if(this.isCredit == false)
		{
			valueType = "Debit";
		}
		return date + " | " + description + " | " + value + " | " + valueType;
	}
}
