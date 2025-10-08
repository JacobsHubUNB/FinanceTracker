

package team13.fft;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;
import team13.fft.view.controllers.AddBuyerController;
import team13.fft.view.controllers.ViewByBuyerController;
import team13.fft.view.controllers.ViewByCategoryController;
import team13.fft.view.controllers.ViewLedgerController;
import team13.fft.view.controllers.ViewTrackedDataController;

public class Main extends Application{

	public static void main(String[] args) {
		launch(args);
	}

	@Override
	public void start(Stage primaryStage) throws Exception {

		GridPane mainLayout = new GridPane(10, 10);
		mainLayout.setPadding(new Insets(10, 10, 10, 10));
		//mainLayout.add(new ViewByBuyerController().getView(), 0, 0);
		//mainLayout.add(new AddBuyerController().getView(), 0, 0);
		//mainLayout.add(new ViewByCategoryController().getView(), 0, 0);
		//mainLayout.add(new ViewLedgerController().getView(), 0, 0);
		mainLayout.add(new ViewTrackedDataController().getView(), 0, 0);
		
		primaryStage.setTitle("Family Finance Tracker");
		primaryStage.setScene(new Scene(mainLayout, 530, 300));
		primaryStage.show();
	}
}
