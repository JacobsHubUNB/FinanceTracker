// Author: E Forward

package team13.fft.view.builders;

import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.Region;
import javafx.scene.layout.GridPane;
import javafx.util.Builder;

public class AddBuyerViewBuilder implements Builder<Region> {
	
	public AddBuyerViewBuilder() {}
	
	@Override
	public Region build() {
		GridPane results = new GridPane(15,15);
		results.setId("load-pane");
		results.add(title(),5,0);
		results.add(idLabel(), 4, 1);
		results.add(idField(), 5, 1);
		results.add(nameLabel(), 4, 2);
		results.add(nameField(), 5, 2);
		results.add(surnameLabel(), 4, 3);
		results.add(surnameField(), 5, 3);
		results.add(buyerButton(), 5, 10);
		return results;
	}
	
	private Node title() {
		Label results = new Label("Enter buyer information");
		return results;
	}
	
	private Node idLabel() {
		Label results = new Label("Buyer ID: ");
		return results;
	}
	
	private Node idField() {
		TextField results = new TextField();
		results.setEditable(true);
		results.setPrefWidth(200);
		return results;
	}
	
	private Node nameLabel() {
		Label results = new Label("Name: ");
		return results;
	}
	
	private Node nameField() {
		TextField results = new TextField();
		results.setEditable(true);
		results.setPrefWidth(200);
		return results;
	}
	
	private Node surnameLabel() {
		Label results = new Label("Last Name: ");
		return results;
	}
	
	private Node surnameField() {
		TextField results = new TextField();
		results.setEditable(true);
		results.setPrefWidth(200);
		return results;
	}
	
	private Node buyerButton() {
		Button results = new Button("Add Buyer");
		return results;
	}
	
}