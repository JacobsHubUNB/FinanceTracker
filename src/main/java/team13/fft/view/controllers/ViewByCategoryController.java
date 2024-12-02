//Author S. Allahviranlou
package team13.fft.view.controllers;

import javafx.scene.layout.Region;
import javafx.util.Builder;
import team13.fft.view.builders.ViewByCategoryBuilder;
import team13.fft.view.builders.ViewLedgerBuilder;

public class ViewByCategoryController {
	
	private Builder<Region> builder;
	
	public ViewByCategoryController()
	{
		this.builder = new ViewByCategoryBuilder();
	}
	
	public Region getView()
	{
		return builder.build();
	}
}
