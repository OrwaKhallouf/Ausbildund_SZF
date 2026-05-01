package at.clup.datenbank;

import at.clup.models.Player;
import at.clup.models.Team;
import at.clup.models.Trainer;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DatabaseManager {
    private Connection connection;
    public DatabaseManager() {
    }

    public Connection connect() throws SQLException {
        if (connection == null || connection.isClosed()) {
            String url = "jdbc:mysql://localhost:3306/sport_clup?useSSL=false&serverTimezone=UTC";
            String user = "root";
            String password = "Khallouf6466";
            connection = DriverManager.getConnection(url, user, password);
        }
        return connection;
    }

    public void disconnect() throws SQLException {
        if (connection != null && !connection.isClosed()) {
            connection.close();
        }
    }
    public List<Object> showItems(int myChoice) {
        List<Object> items = new ArrayList<>();
        Object object;
        String sqlStatement;
        if (myChoice == 1) sqlStatement = "SELECT * FROM player";
        else if (myChoice == 2)sqlStatement = "SELECT * FROM trainer";
        else sqlStatement = "SELECT * FROM team";
        try {
            connection = connect();
            Statement statement = connection.createStatement();
            ResultSet resultSet = statement.executeQuery(sqlStatement);
            String id,
                    name,
                    surname,
                    birthday,
                    telefon,
                    address,
                    position,
                    qualifications;
            int goals;
            while (resultSet.next()){
                if (myChoice == 1 ) id = resultSet.getString("player_id");
                else if (myChoice == 2)id = resultSet.getString("trainer_id");
                else id = resultSet.getString("team_id");
                name = resultSet.getString("name");
                if (myChoice == 3){
                    object = new Team(id,name);
                    items.add(object);
                } else  {
                    surname = resultSet.getString("surname");
                    birthday = resultSet.getString("birthday");
                    telefon = resultSet.getString("telefon");
                    address = resultSet.getString("address");
                    if (myChoice == 1){
                        position = resultSet.getString("position");
                        goals = resultSet.getInt("goals");
                        object = new Player(id,name,surname,birthday,telefon,address,position,goals);
                        items.add(object);
                    }else  {
                        qualifications = resultSet.getString("qualifications");
                        object = new Trainer(id, name, surname, birthday, telefon, address, qualifications);
                        items.add(object);
                    }
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return items;
    }
    public void insertId(String teamId,String id, int myChoice) throws SQLException {
        String sqlOrder;
        if (myChoice == 1) sqlOrder = "UPDATE team set player_id = ? WHERE team_id = ? ";
        else sqlOrder = "UPDATE team set trainer_id = ? WHERE team_id = ? ";
        try {
            connection = connect();
            PreparedStatement statement = connection.prepareStatement(sqlOrder);
            statement.setString(1,id);
            statement.setString(2, teamId);
            statement.executeUpdate();
            statement.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }finally {
            disconnect();
        }
    }
}
