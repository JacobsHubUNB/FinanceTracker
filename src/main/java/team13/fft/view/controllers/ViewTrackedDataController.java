//Author: S. Allahviranlou
package team13.fft.view.controllers;

import javafx.scene.layout.Region;
import javafx.util.Builder;
import team13.fft.view.builders.ViewTrackedDataBuilder;

public class ViewTrackedDataController {
	
	private Builder<Region> builder;
	
	public ViewTrackedDataController()
	{
		this.builder = new ViewTrackedDataBuilder();
	}
	
	public Region getView()
	{
		return builder.build();
	}
}
