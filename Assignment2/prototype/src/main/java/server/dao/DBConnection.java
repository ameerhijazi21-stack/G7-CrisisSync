package server.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * SHARED FILE (Stage 0). The only place that opens JDBC connections. Only server.dao uses it.
 *
 * Defaults: jdbc:mysql://localhost:3306/crisissync_proto, user root.
 * Never commit your password. Pass it when running the server:
 *   java -Ddb.password=YOUR_PASSWORD -jar G7_Prototype_Server.jar
 * Optional: -Ddb.url=...  -Ddb.user=...
 */
public final class DBConnection {

    private static final String URL = System.getProperty("db.url",
            "jdbc:mysql://localhost:3306/crisissync_proto?serverTimezone=Asia/Jerusalem");
    private static final String USER = System.getProperty("db.user", "root");
    private static final String PASSWORD = System.getProperty("db.password", "");

    private DBConnection() { }

    /** Opens a new connection. Close it with try-with-resources. */
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}
