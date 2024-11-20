package team13.fft.model;
import java.util.ArrayList;

import team13.fft.datastore.DataReader;

public class TransactionList {
	private ArrayList<Transaction> transactionList;
	
	//Author: Sahand Allahviranlou and sam
	public TransactionList(DataReader<Transaction> reader)
	{
		transactionList = reader.load();
		if (transactionList == null) {
			transactionList = new ArrayList<>();
		}
	}
}
