package team13.fft.view.builders;

import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.Region;
import javafx.scene.layout.GridPane;
import javafx.util.Builder;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import team13.fft.model.TransactionList;
import team13.fft.model.TransactionsModel;
import team13.fft.model.Transaction;
import team13.fft.datastore.DataWriter;
import team13.fft.datastore.TransactionWriter;
import java.time.LocalDate;

public class ViewLedgerBuilder implements Builder<Region>{
	TransactionList list;
	String fileName;
	DataWriter writer;
	TransactionsModel model;

	//Author S. Allahviranlou
	public ViewLedgerBuilder(TransactionList list, String fileName, TransactionsModel model)
	{
		this.list = list;
		this.fileName = fileName;
		writer = new TransactionWriter(fileName,list);
		this.model = model;
	}
	
	//Author S. Allahviranlou
	@Override
	public Region build()
	{
		GridPane results = new GridPane(15,15);
		results.add(title(), 5, 0);
		
		if(writer.upload() == true)
		{
			results.add(transactionList(), 5, 1);
			results.add(sucessMessage(), 5, 2);
		}
		else
		{
			results.add(failureMessage(), 5, 1);
		}
		
		results.add(backButton(), 3, 15);
		return results;
	}
	
	//Author S. Allahviranlou
	private Node backButton()
	{
		Button results = new Button("Back");
		return results;
	}
	
	//Author S. Kyataka
	private Node transactionList()
	{
		TableView<Transaction> results = new TableView<>(model.getTransactionList());
		
		TableColumn<Transaction, LocalDate> dateColumn = new TableColumn<Transaction, LocalDate>("Date");
		dateColumn.setCellValueFactory(new PropertyValueFactory<Transaction, LocalDate>("dateString"));
		
		TableColumn<Transaction, String> descColumn = new TableColumn<Transaction, String>("Description");
		descColumn.setCellValueFactory(new PropertyValueFactory<Transaction, String>("description"));
		
		TableColumn<Transaction, Double> valueColumn = new TableColumn<Transaction, Double>("Value");
		valueColumn.setCellValueFactory(new PropertyValueFactory<Transaction, Double>("value"));
		
		TableColumn<Transaction, Boolean> isCreditColumn = new TableColumn<Transaction, Boolean>("IsCredit");
		isCreditColumn.setCellValueFactory(new PropertyValueFactory<Transaction, Boolean>("isCredit"));
		
		results.getColumns().add(dateColumn);
		results.getColumns().add(descColumn);
		results.getColumns().add(valueColumn);
		results.getColumns().add(isCreditColumn);
		results.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);	
		return results;
	}
	
	//Author S. Allahviranlou
	private Label title()
	{
		Label results = new Label("Ledger View");
		return results;
	}
	
	//Author S. Allahviranou
	private Label sucessMessage()
	{
		Label results = new Label("Ledger Printed to File Succesfull!");
		return results;
	}
	
	//Author S. Allahviranlou
	private Label failureMessage()
	{
		Label results = new Label("Ledger Failed to Print to File!");
		return results;
	}
}
