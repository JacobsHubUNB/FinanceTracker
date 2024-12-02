//Author S. Allahviranlou
package team13.fft.view.controllers;

import javafx.scene.layout.Region;
import javafx.util.Builder;
import team13.fft.view.builders.ViewLedgerBuilder;
import team13.fft.model.TransactionList;

public class ViewLedgerController {
	
	private Builder<Region> builder;
	
	public ViewLedgerController(String fileName, TransactionList list)
	{
		this.builder = new ViewLedgerBuilder(list,fileName);
	}
	
	public Region getView()
	{
		return builder.build();
	}
}
