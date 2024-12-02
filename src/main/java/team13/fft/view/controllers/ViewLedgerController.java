//Author S. Allahviranlou
package team13.fft.view.controllers;

import javafx.scene.layout.Region;
import javafx.util.Builder;
import team13.fft.view.builders.ViewLedgerBuilder;

public class ViewLedgerController {
	
	private Builder<Region> builder;
	
	public ViewLedgerController()
	{
		this.builder = new ViewLedgerBuilder();
	}
	
	public Region getView()
	{
		return builder.build();
	}
}
