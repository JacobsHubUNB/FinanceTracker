//Author S. Allahviranlou
package team13.fft.view.controllers;

import javafx.scene.layout.Region;
import javafx.util.Builder;
import team13.fft.view.builders.ViewLedgerBuilder;
import team13.fft.model.TransactionList;
import team13.fft.model.TransactionsModel;

public class ViewLedgerController {
	
	private Builder<Region> builder;
	
	public ViewLedgerController(String fileName, TransactionList list, TransactionsModel model)
	{
		this.builder = new ViewLedgerBuilder(list,fileName,model);
	}
	
	public Region getView()
	{
		return builder.build();
	}
}
