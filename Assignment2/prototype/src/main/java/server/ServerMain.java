package server;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.SplitPane;
import javafx.stage.Stage;
import server.boundary.EventLogPanel;
import server.boundary.ServerMonitorScreen;
import server.control.CrisisSyncServer;

/**
 * SHARED FILE (Stage 0). Starts the OCSF server and opens the server window.
 * Run:  java -Ddb.password=YOUR_PASSWORD -jar G7_Prototype_Server.jar [port]
 * Default port: 5555
 */
public class ServerMain extends Application {

    public static final int DEFAULT_PORT = 5555;

    private CrisisSyncServer server;

    @Override
    public void start(Stage stage) throws Exception {
        int port = DEFAULT_PORT;
        if (!getParameters().getRaw().isEmpty()) {
            port = Integer.parseInt(getParameters().getRaw().get(0));
        }

        // Screens register as listeners before the server starts, so no event is missed.
        ServerMonitorScreen monitor = new ServerMonitorScreen();
        EventLogPanel eventLog = new EventLogPanel();

        server = new CrisisSyncServer(port);
        server.listen();

        SplitPane root = new SplitPane(monitor.createView(), eventLog.createView());
        stage.setTitle("CrisisSync Server - port " + port);
        stage.setScene(new Scene(root, 900, 500));
        stage.show();
    }

    @Override
    public void stop() throws Exception {
        if (server != null) {
            server.close();
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}
