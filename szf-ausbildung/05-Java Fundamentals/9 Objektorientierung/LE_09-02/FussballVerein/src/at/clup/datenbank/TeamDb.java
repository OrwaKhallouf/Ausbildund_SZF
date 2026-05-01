package at.clup.datenbank;

import at.clup.models.Player;
import at.clup.models.Team;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class TeamDb {
    DatabaseManager dbManager = new DatabaseManager();
    Connection connection;

    public TeamDb() {
    }
    public void insertTeam(Team team) throws SQLException {
        String sqlOrder = "INSERT INTO team (team_id, name) VALUES (?, ?)";
        try {
            connection = dbManager.connect();
            PreparedStatement statement = connection.prepareStatement(sqlOrder);
            statement.setString(1, team.getTeamId());
            statement.setString(2, team.getName());
            statement.executeUpdate();
            statement.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        dbManager.disconnect();
    }
}
