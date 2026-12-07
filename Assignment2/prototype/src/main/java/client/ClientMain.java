package client;

import client.boundary.ConnectScreen;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

/**
 * SHARED FILE (Stage 0). Opens the connect screen.
 * Run:  java -jar G7_Prototype_Client.jar
 */
public class ClientMain extends Application {

    @Override
    public void start(Stage stage) {
        ConnectScreen connectScreen = new ConnectScreen(stage);
        stage.setTitle("CrisisSync Client");
        stage.setScene(new Scene(connectScreen.createView(), 420, 260));
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
