//Author: Sinethemba Mdluli
package team13.fft.view.builders;

import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.Region;
import javafx.scene.layout.GridPane;
import javafx.util.Builder;

public class ViewByBuyerBuilder implements Builder<Region>{

	public ViewByBuyerBuilder() {
		
	}
	public Region build() {
		GridPane result = new GridPane(15,15);
		result.add(title(),8,0);
		result.add(backButton(),3,15);
		
		return result;
	}
	private Label title() 
	{
		Label result = new Label("View By Buyer");
		return result;
	}
	private Node backButton() {
		Button result = new Button("Back");
		return result;
	}
}
