// @ author Sinethemba Mdluli 3763790
package team13.fft.model;
import java.time.LocalDate;
import java.util.ArrayList;

public class TransactionList {
	private ArrayList<Transaction> transactionList;
	private int month;
//modified Constructor
	public TransactionList(int month)
	{
		transactionList = new ArrayList<Transaction>();
		this.month = month;
		
	}
// added a get month method
	public int getMonth() {
		return month;
	}
	public void addTransaction(Transaction T) {
		transactionList.add(T);
	}
}
