package team13.fft;
import javafx.application.Application;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.layout.GridPane;

public class Main extends Application {
	public static void main(String[] args) {
		launch(args);
	}
	@Override
	public void start(Stage primaryStage) throws Exception {
		GridPane mainLayout = new GridPane(20,20);
		primaryStage.setTitle("Family Finance Tracker");
		primaryStage.setScene(new Scene(mainLayout, 500, 500));
		primaryStage.show();		
	}

}
