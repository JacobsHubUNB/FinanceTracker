//Author S. Allahviranlou
package team13.fft.view.builders;

import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.Region;
import javafx.scene.layout.GridPane;
import javafx.util.Builder;
import team13.fft.model.TransactionList;
import team13.fft.datastore.DataWriter;
import team13.fft.datastore.TransactionWriter;

public class ViewLedgerBuilder implements Builder<Region>{
	TransactionList list;
	String fileName;
	DataWriter writer;
	
	public ViewLedgerBuilder(TransactionList list, String fileName)
	{
		this.list = list;
		this.fileName = fileName;
		writer = new TransactionWriter(fileName,list);
	}
	
	public Region build()
	{
		GridPane results = new GridPane(15,15);
		results.add(title(), 5, 0);
		results.add(transactionList(), 5, 1);
		results.add(backButton(), 3, 15);
		return results;
	}
	
	private Node backButton()
	{
		Button results = new Button("Back");
		return results;
	}
	
	private Label transactionList()
	{
		Label results = new Label("Printing Transactions To File...");
		return results;
	}
	
	private Label title()
	{
		Label results = new Label("Ledger View");
		return results;
	}
}
