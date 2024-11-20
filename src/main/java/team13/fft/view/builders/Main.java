// Author: E Forward

package team13.fft.view.builders;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

public class Main extends Application{

	public static void main(String[] args) {
		launch(args);
	}

	@Override
	public void start(Stage primaryStage) throws Exception {
		
		GridPane mainLayout = new GridPane(10, 10);
		mainLayout.setPadding(new Insets(10, 10, 10, 10));
		mainLayout.add(new AddBuyerController().getView(), 0, 0);
		
		primaryStage.setTitle("Family Finance Tracker");
		primaryStage.setScene(new Scene(mainLayout, 530, 300));
		primaryStage.show();
	}

}
