package at.clup.datenbank;

import at.clup.models.Match;
import at.clup.models.Player;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class MatchDb {
    DatabaseManager dbManager = new DatabaseManager();
    Connection connection;

    public MatchDb() {
    }

    public void insertMatch(Match match) throws SQLException {
        String sqlOrder = "INSERT INTO match (match_id, first_team_id, second_team_id, date, first_team_goals, second_team_goals, result) VALUES (?, ?, ?, ?, ?, ?, ?)";
        try {
            connection = dbManager.connect();
            PreparedStatement statement = connection.prepareStatement(sqlOrder);
            statement.setString(1, match.getMatchId());
            statement.setString(2, match.getFirstTeam().getTeamId());
            statement.setString(3, match.getSecondTeam().getTeamId());
            statement.setString(4, match.getDate());
            statement.setInt(5, match.getFirstGoals());
            statement.setInt(6, match.getSecondGoals());
            statement.setString(7,match.getResult());
            statement.executeUpdate();
            statement.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        dbManager.disconnect();
    }
}
