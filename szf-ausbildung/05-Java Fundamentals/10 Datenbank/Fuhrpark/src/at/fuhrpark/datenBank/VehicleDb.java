package at.fuhrpark.datenBank;

import at.fuhrpark.models.vehicle.Bicycle;
import at.fuhrpark.models.vehicle.Car;
import at.fuhrpark.models.vehicle.Motorcycle;
import at.fuhrpark.models.vehicle.Truck;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class VehicleDb {
    DatabaseManager dp = new DatabaseManager();
    Connection connection;

    public VehicleDb() {
    }

    public void insertCar(Car car) throws SQLException {
        String sqlStatement = "INSERT INTO vehicles (id_vehicle, mark, licensePlate, manufactureYear, mileage, fuelLevel, type, seats) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        try {
            connection = dp.connect();
            PreparedStatement statement = connection.prepareStatement(sqlStatement);
            statement.setString(1, car.getVehicleId());
            statement.setString(2, car.getMark());
            statement.setString(3, car.getLicensePlate());
            statement.setInt(4, car.getManufactureYear());
            statement.setDouble(5, car.getMileage());
            statement.setDouble(6, car.getFuelLevel());
            statement.setString(7, car.getType());
            statement.executeUpdate();
            statement.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        dp.disconnect();
    }
    public void insertTruck(Truck truck) throws SQLException {
        String sqlStatement = "INSERT INTO vehicles (id_vehicle, mark, licensePlate, manufactureYear, mileage, fuelLevel,capacity) VALUES (?, ?, ?, ?, ?, ?, ?)";
        try {
            connection = dp.connect();
            PreparedStatement statement = connection.prepareStatement(sqlStatement);
            statement.setString(1, truck.getVehicleId());
            statement.setString(2, truck.getMark());
            statement.setString(3, truck.getLicensePlate());
            statement.setInt(4, truck.getManufactureYear());
            statement.setDouble(5, truck.getMileage());
            statement.setDouble(6, truck.getFuelLevel());
            statement.setDouble(7, truck.getCapacity());
            statement.executeUpdate();
            statement.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        dp.disconnect();
    }
    public void insertMotorcycle(Motorcycle motorcycle) throws SQLException {
        String sqlStatement = "INSERT INTO vehicles (id_vehicle, mark, licensePlate, manufactureYear, mileage, fuelLevel, motorcycleType) VALUES (?, ?, ?, ?, ?, ?, ?)";
        try {
            connection = dp.connect();
            PreparedStatement statement = connection.prepareStatement(sqlStatement);
            statement.setString(1, motorcycle.getVehicleId());
            statement.setString(2, motorcycle.getMark());
            statement.setString(3, motorcycle.getLicensePlate());
            statement.setInt(4, motorcycle.getManufactureYear());
            statement.setDouble(5, motorcycle.getMileage());
            statement.setDouble(6, motorcycle.getFuelLevel());
            statement.setString(7, motorcycle.getMotorcycleType());
            statement.executeUpdate();
            statement.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        dp.disconnect();
    }
    public void insertBicycle(Bicycle bicycle) throws SQLException {
        String sqlStatement = "INSERT INTO vehicles (id_vehicle, mark, licensePlate, manufactureYear, mileage, gears) VALUES (?, ?, ?, ?, ?, ?)";
        try {
            connection = dp.connect();
            PreparedStatement statement = connection.prepareStatement(sqlStatement);
            statement.setString(1, bicycle.getVehicleId());
            statement.setString(2, bicycle.getMark());
            statement.setString(3, bicycle.getLicensePlate());
            statement.setInt(4, bicycle.getManufactureYear());
            statement.setDouble(5, bicycle.getMileage());
            statement.setInt(6, bicycle.getNumberOfGears());
            statement.executeUpdate();
            statement.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        dp.disconnect();
    }
    public List<Object> showVehicles(int myChoice){
        List<Object> vehicles = new ArrayList<>();
        Object object;
        String sqlStatement;
        if (myChoice == 1) sqlStatement = "SELECT * FROM vehicles WHERE type IS NOT NULL";
        else if (myChoice == 2) sqlStatement = "SELECT * FROM vehicles WHERE capacity IS NOT NULL";
        else if (myChoice == 3) sqlStatement = "SELECT * FROM vehicles WHERE motorcycleType IS NOT NULL";
        else sqlStatement = "SELECT * FROM vehicles WHERE gears IS NOT NULL";
        try {
            connection = dp.connect();
            Statement statement = connection.createStatement();
            ResultSet resultSet = statement.executeQuery(sqlStatement);
            String type, motorcycleType;
            int numberOfSeats, gears;
            double capacity;
            while (resultSet.next()){
                String id = resultSet.getString("id_vehicle");
                String mark = resultSet.getString("mark");
                String licensePlate = resultSet.getString("licensePlate");
                int manufactureYear = resultSet.getInt("manufactureYear");
                double mileage = resultSet.getDouble("mileage");
                double fuelLevel = resultSet.getDouble("fuelLevel");
                if (myChoice == 1){
                    type = resultSet.getString("type");
                    numberOfSeats = resultSet.getInt("seats");
                    object = new Car(id,mark,licensePlate,manufactureYear,mileage,fuelLevel,numberOfSeats,type);
                    vehicles.add(object);
                } else if (myChoice ==2) {
                    capacity = resultSet.getDouble("capacity");
                    object = new Truck(id,mark,licensePlate,manufactureYear,mileage,fuelLevel,capacity);
                    vehicles.add(object);
                } else if (myChoice == 3) {
                    motorcycleType = resultSet.getString("motorcycleType");
                    object = new Motorcycle(id,mark,licensePlate,manufactureYear,mileage,fuelLevel,motorcycleType);
                    vehicles.add(object);
                }else {
                    gears = resultSet.getInt("gears");
                    object = new Bicycle(id,mark,licensePlate,manufactureYear,mileage,gears);
                    vehicles.add(object);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return vehicles;
    }
}
