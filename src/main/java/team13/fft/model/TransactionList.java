package team13.fft.model;
import java.time.LocalDate;
import java.util.ArrayList;

import team13.fft.datastore.DataReader;

//Authors: Sahand Allahviranlou, Sam, and S. Mdluli
public class TransactionList implements ObjectList<Transaction>{
	private ArrayList<Transaction> transactionList;
	private int month;
	private int year;
	//Authors: Sahand Allahviranlou, Sam, and S. Mdluli
	public TransactionList(DataReader<Transaction> reader)
	{
		transactionList = reader.load();
		
		if (transactionList != null && transactionList.size() > 0) {
			month = transactionList.get(0).getDate().getMonthValue();
			year = transactionList.get(0).getDate().getYear();
		}
		else{
			transactionList = new ArrayList<>();
			month = LocalDate.now().getMonthValue();
			year = LocalDate.now().getYear();
		}
	}
	
	//Author S. Mdluli
	public int getMonth() {
		return month;
	}
	//Author S. Mdluli
	public void addTransaction(Transaction t) {
		transactionList.add(t);
	}
	//Author S. Mdluli
	public int getYear() {
		return year;
	}
	
	//Author: Sam Kyataka
	public ArrayList<Transaction> getList() {
		ArrayList<Transaction> copy = new ArrayList<Transaction>(transactionList.size());
		
		for (int i = 0; i < transactionList.size(); i++) {
			Transaction transaction = transactionList.get(i);
			
			LocalDate date = transaction.getDate();
			String desc = transaction.getDescription();
			double value = transaction.getValue();
			boolean isCredit = transaction.getIsCredit();
			
			if (transaction instanceof StoredTransaction) {
				int points = ((StoredTransaction)transaction).getPoints();
				boolean repeatStatus = ((StoredTransaction)transaction).getRepeatStatus();
				
				transaction = new StoredTransaction(date, desc, value, isCredit, points, repeatStatus);
			}
			else {
				transaction = new Transaction(date, desc, value, isCredit);
			}
					
			copy.add(transaction);
		}
		return copy;
	}
}