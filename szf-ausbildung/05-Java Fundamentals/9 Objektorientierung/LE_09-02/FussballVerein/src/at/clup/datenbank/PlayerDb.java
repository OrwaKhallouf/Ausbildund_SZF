package at.clup.datenbank;

import at.clup.models.Player;
import at.clup.models.Team;
import at.clup.models.Trainer;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PlayerDb {
    DatabaseManager dbManager = new DatabaseManager();
    Connection connection;

    public PlayerDb() {
    }

    public void insertPlayer(Player player) throws SQLException {
        String sqlOrder = "INSERT INTO player (player_id, name, surname, birthday, telefon, address) VALUES (?, ?, ?, ?, ?, ?)";
        try {
            connection = dbManager.connect();
            PreparedStatement statement = connection.prepareStatement(sqlOrder);
            statement.setString(1, player.getPersonId());
            statement.setString(2, player.getName());
            statement.setString(3, player.getSurname());
            statement.setString(4, player.getBirthday());
            statement.setString(5, player.getTelefon());
            statement.setString(6, player.getAddress());
            statement.executeUpdate();
            statement.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        dbManager.disconnect();
    }

}
