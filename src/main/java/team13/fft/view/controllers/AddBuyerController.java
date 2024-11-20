// Author: E Forward

package team13.fft.view.controllers;

import javafx.scene.layout.Region;
import javafx.util.Builder;
import team13.fft.view.builders.AddBuyerViewBuilder;

public class AddBuyerController {

	private Builder<Region> builder;
	
	public AddBuyerController () {
		this.builder = new AddBuyerViewBuilder();
	}
	
	public Region getView () {
		return builder.build();
	}
	
}
