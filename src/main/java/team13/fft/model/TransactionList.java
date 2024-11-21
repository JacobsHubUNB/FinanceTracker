package team13.fft.model;
import java.util.ArrayList;
import team13.fft.datastore.DataReader;

public class TransactionList {
	private ArrayList<Transaction> transactionList;
	private int month;
	//Author: Sahand Allahviranlou
	public TransactionList(int month, DataReader<Transaction> reader)
	{
		transactionList = reader.load();
		if(transactionList == null) {
			transactionList = new ArrayList<Transaction>();
		}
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
