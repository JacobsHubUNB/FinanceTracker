package team13.fft.model;

import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import team13.fft.datastore.DataReader;

public class TransactionsModel {
	private TransactionList list;
	private final DataReader<Transaction> reader;
	private final StringProperty bankStatementProperty;
	private final ObservableList<Transaction> observableTransactionList;
	
	public TransactionsModel(DataReader<Transaction> reader) {
		this.reader = reader;
		list = null;
		bankStatementProperty = new SimpleStringProperty("");
		observableTransactionList = FXCollections.observableArrayList();
	}
	
	public StringProperty bankStatement() {
		return bankStatementProperty;
	}
	
	public ObservableList<Transaction> getTransactionList(){
		return observableTransactionList;
	}
	
	public void setBankStatement(String fileName) {
		bankStatementProperty.set(fileName);
	}
	
	public void loadTransactions(String fileName) {
		reader.setFileName(fileName);
		list = new TransactionList(reader);
		for(Transaction t: list.getList()) {
			System.out.println(t);
		}
		observableTransactionList.setAll(list.getList());
	}
}