package at.fuhrpark.datenBank;

import java.sql.*;
import java.util.Properties;
import java.io.FileInputStream;

public class DatabaseManager {
    private Connection connection;
    public DatabaseManager() {
    }

    public Connection connect() throws SQLException {
        if (connection == null || connection.isClosed()) {
            try (FileInputStream fis = new FileInputStream("db.properties")) {
                Properties props = new Properties();
                props.load(fis);
                String url = props.getProperty("db.url");
                String user = props.getProperty("db.user");
                String password = props.getProperty("db.password");
                connection = DriverManager.getConnection(url, user, password);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return connection;
    }

    public void disconnect() throws SQLException {
        if (connection != null && !connection.isClosed()) {
            connection.close();
        }
    }

}
