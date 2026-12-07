package client.boundary;

import javafx.scene.Parent;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

/**
 * OWNER: Mohamed.
 * First client screen: server IP + port (no hard-coded localhost) and a Connect button.
 */
public class ConnectScreen {

    private final Stage stage;

    public ConnectScreen(Stage stage) {
        this.stage = stage;
    }

    public Parent createView() {
        // TODO (Mohamed):
        //  TextField ip, TextField port (default 5555), Button "Connect", Label for errors.
        //  On click:
        //    ClientContext ctx = ClientContext.connect(ip, port);   // IOException -> show error
        //    EquipmentTableScreen table = new EquipmentTableScreen(ctx);
        //    stage.setScene(new Scene(table.createView(), 900, 600));
        return new VBox(new Label("Connect screen (TODO Mohamed)"));
    }
}
