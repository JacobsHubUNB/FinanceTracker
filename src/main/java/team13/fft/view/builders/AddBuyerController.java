// Author: E Forward

package team13.fft.view.builders;

import javafx.scene.layout.Region;
import javafx.util.Builder;

public class AddBuyerController {

	private Builder<Region> builder;
	
	public AddBuyerController () {
		this.builder = new AddBuyerViewBuilder();
	}
	
	public Region getView () {
		return builder.build();
	}
	
}
