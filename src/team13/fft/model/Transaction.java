//Author: Sahand Allahviranlou
package team13.fft.model;
import java.time.LocalDate;

public abstract class Transaction {
	private LocalDate date;
	private String description;
	private double value;
	private double balance;
	
	public Transaction(LocalDate date, String description, double value, double balance)
	{
		this.date = date;
		this.description = description;
		this.value = value;
		this.balance = balance;
	}
	
	
}
