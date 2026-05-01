package at.fuhrpark.datenBank;

import at.fuhrpark.models.movement.Movement;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class MovementDb {
    DatabaseManager dp = new DatabaseManager();
    Connection connection;

    public void insertMovement(Movement movement) throws SQLException {
        String sql = "INSERT INTO movement (id_movement, date, startKm, endKm, id_driver, id_vehicle) VALUES (?, ?, ?, ?, ?, ?)";
        try {
            connection = dp.connect();
            PreparedStatement statement = connection.prepareStatement(sql);
            statement.setString(1, movement.getMovementId());
            statement.setString(2, movement.getDate());
            statement.setDouble(3, movement.getStartKm());
            statement.setDouble(4, movement.getEndKm());
            statement.setString(5, movement.getDriverId());
            statement.setString(6, movement.getVehicleId());
            statement.executeUpdate();
            statement.close();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            dp.disconnect();
        }
    }
}
