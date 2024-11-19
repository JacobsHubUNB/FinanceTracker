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
	
	public LocalDate getDate()
	{
		LocalDate temp = date;
		return temp;
	}
	
	public String getDescription()
	{
		String temp = description;
		return temp;
	}
	
	public double getValue()
	{
		double temp = value;
		return temp;
	}
	
	public boolean getIsCredit()
	{
		boolean temp = isCredit;
		return temp;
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
