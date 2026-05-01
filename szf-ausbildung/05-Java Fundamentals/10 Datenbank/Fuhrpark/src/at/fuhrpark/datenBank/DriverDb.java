package at.fuhrpark.datenBank;

import at.fuhrpark.models.employee.Driver;

import java.sql.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class DriverDb {
    DatabaseManager dp = new DatabaseManager();
    Connection connection;
    public DriverDb() {
    }
    public void insertDriver(Driver driver) throws SQLException {
        String sqlOrder = "INSERT INTO drivers (id_driver, name, surname, birthday, telefon, address) VALUES (?, ?, ?, ?, ?, ?)";
        //DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd.MM.yyyy");
        // LocalDate localDate = LocalDate.parse(driver.getBirthday(), formatter);
        try {
            connection = dp.connect();
            PreparedStatement statement = connection.prepareStatement(sqlOrder);
            statement.setString(1, driver.getDriverId());
            statement.setString(2, driver.getName());
            statement.setString(3, driver.getSurname());
            statement.setString(4, driver.getBirthday());// statement.setDate(4, java.sql.Date.valueOf(localDate));
            statement.setString(5, driver.getTelefon());
            statement.setString(6, driver.getAddress());
            statement.executeUpdate();
            statement.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        dp.disconnect();
    }
    public List<Driver> showDrivers() {
        List<Driver> drivers = new ArrayList<>();
        String sqlStatement = "SELECT * FROM drivers";
        try {
            connection = dp.connect();
            Statement statement = connection.createStatement();
            ResultSet resultSet = statement.executeQuery(sqlStatement);
            Driver driver;
            String id,
                    name,
                    surname,
                    birthday,
                    telefon,
                    address;
            while (resultSet.next()){
                id = resultSet.getString("id_driver");
                name = resultSet.getString("name");
                surname = resultSet.getString("surname");
                birthday = resultSet.getString("birthday");// LocalDate date = resultSet.getDate("geburtsdatum").toLocalDate();birthday = date.format(DateTimeFormatter.ofPattern("dd.MM.yyyy"));
                telefon = resultSet.getString("telefon");
                address = resultSet.getString("address");
                driver = new Driver(id,name,surname,birthday,telefon,address);
                drivers.add(driver);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return drivers;
    }
}
