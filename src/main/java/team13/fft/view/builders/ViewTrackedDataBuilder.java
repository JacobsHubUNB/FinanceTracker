//Author: S. Allahviranlou
package team13.fft.view.builders;

import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.Region;
import javafx.scene.layout.GridPane;
import javafx.util.Builder;

public class ViewTrackedDataBuilder implements Builder<Region> 
{
	public ViewTrackedDataBuilder()
	{
	}
	
	@Override
	public Region build()
	{
		GridPane results = new GridPane(15,15);
		results.setId("load-pane");
		results.add(title(),5,0);
		results.add(viewLedgerButton(),5,1);
		results.add(viewByCategoryButton(), 5, 2);
		results.add(viewByBuyerButton(), 5, 3);
		return results;
	}
	
	private Node title()
	{
		Label results = new Label("Viewing Options");
		return results;
	}
	
	private Node viewLedgerButton()
	{
		Button results = new Button("Ledger");
		return results;
	}
	
	private Node viewByCategoryButton()
	{
		Button results = new Button("Category");
		return results;
	}
	
	private Node viewByBuyerButton()
	{
		Button results = new Button("Buyer");
		return results;
	}
}
