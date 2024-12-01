//Author: S. Allahviranlou
package team13.fft.view.controllers;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

public class ViewTrackedDataController extends Application {
	
	public static void main(String[] args)
	{
		launch(args);
	}
	
	@Override
	public void start(Stage primaryStage) throws Exception 
	{
		GridPane mainLayout = new GridPane(20,20);
		primaryStage.setTitle("Family Finance Manager");
		primaryStage.setScene(new Scene(mainLayout,1200,800));
		primaryStage.show();
	}
}
