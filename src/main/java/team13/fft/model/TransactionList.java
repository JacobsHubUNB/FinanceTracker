package team13.fft.model;
import java.util.ArrayList;

public class TransactionList {
	private ArrayList<Transaction> transactionList;
	private int month;
	//Author: Sahand Allahviranlou
	public TransactionList(int month)
	{
		transactionList = new ArrayList<Transaction>();
		this.month = month;
	}
//Author Sinethemba Mdluli
	public int getMonth() {
		return month;
	}
//Author Sinethemba Mdluli
	public void addTransaction(Transaction T) {
		transactionList.add(T);
	}
}
