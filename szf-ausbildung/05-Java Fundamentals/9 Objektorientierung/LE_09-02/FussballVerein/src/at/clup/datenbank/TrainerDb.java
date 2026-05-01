package at.clup.datenbank;

import at.clup.models.Player;
import at.clup.models.Trainer;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class TrainerDb {
    DatabaseManager dbManager = new DatabaseManager();
    Connection connection;

    public TrainerDb() {
    }
    public void insertTrainer(Trainer trainer) throws SQLException {
        String sqlOrder = "INSERT INTO trainer (trainer_id, name, surname, birthday, telefon, address) VALUES (?, ?, ?, ?, ?, ?)";
        try {
            connection = dbManager.connect();
            PreparedStatement statement = connection.prepareStatement(sqlOrder);
            statement.setString(1, trainer.getPersonId());
            statement.setString(2, trainer.getName());
            statement.setString(3, trainer.getSurname());
            statement.setString(4, trainer.getBirthday());
            statement.setString(5, trainer.getTelefon());
            statement.setString(6, trainer.getAddress());
            statement.executeUpdate();
            statement.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        dbManager.disconnect();
    }
}
