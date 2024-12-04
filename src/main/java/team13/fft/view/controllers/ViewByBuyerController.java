package team13.fft.view.controllers;

import javafx.scene.layout.Region;
import javafx.util.Builder;
import team13.fft.view.builders.AddBuyerViewBuilder;
import team13.fft.view.builders.ViewByBuyerBuilder;
public class ViewByBuyerController {

	private Builder<Region> builder;
	
	public ViewByBuyerController () {
		this.builder = new ViewByBuyerBuilder();
	}
	
	public Region getView () {
		return builder.build();
	}
}
