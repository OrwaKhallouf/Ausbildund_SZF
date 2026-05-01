package at.fuhrpark;

import at.fuhrpark.datenBank.DriverDb;
import at.fuhrpark.datenBank.MovementDb;
import at.fuhrpark.datenBank.VehicleDb;
import at.fuhrpark.models.employee.Driver;
import at.fuhrpark.models.movement.Movement;
import at.fuhrpark.models.vehicle.*;
import at.fuhrpark.operations.ParkManager;
import at.fuhrpark.operations.DriverManager;
import at.fuhrpark.operations.MovementManager;
import at.fuhrpark.operations.VehicleManager;
import at.khallouf.validity.Validity;

import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws SQLException {
        int userChoice = 0;
        int typChoice;
        String userChoiceStr;
        List<Driver> drivers;
        List<Object> vehicles;
        Scanner scanner = new Scanner(System.in);
        Validity validity = new Validity();
        VehicleDb vehicleDb = new VehicleDb();
        DriverDb driverDb = new DriverDb();
        MovementDb movementDb = new MovementDb();
        ParkManager parkManager = new ParkManager();
        DriverManager driverManager = new DriverManager();
        MovementManager movementManager = new MovementManager();
        VehicleManager vehicleManager = new VehicleManager();
        String[] myMenu = {"-1- Fahrzeug hinzufügen",
                "-2- Fahrer*innen  hinzufügen",
                "-3- Fahrzeuge Daten zeigen",
                "-4- Fahrer*innen Daten zeigen",
                "-5- Fahrt hinzufügen",
                "-0- Programm beenden"};
        do {
            parkManager.myMenuList(myMenu);
            userChoiceStr = scanner.nextLine();
            if (validity.checkInt(userChoiceStr)) {
                userChoice = Integer.parseInt(userChoiceStr);
                if (userChoice >= 0 && userChoice <= 5) {
                    switch (userChoice) {
                        case 1 -> {
                            for (VehicleType vehicleType: VehicleType.values()){
                                System.out.println(vehicleType);
                            }
                            typChoice = parkManager.intChoice("Drücken Sie bitte die Fahrzeugnummer",4);
                            switch (typChoice){
                                case 1 ->{
                                    Car car = (Car) vehicleManager.createVehicle(1);
                                    vehicleDb.insertCar(car);
                                }
                                case 2 ->{
                                    Truck truck = (Truck) vehicleManager.createVehicle(2);
                                    vehicleDb.insertTruck(truck);
                                }
                                case 3 ->{
                                    Motorcycle motorcycle = (Motorcycle) vehicleManager.createVehicle(3);
                                    vehicleDb.insertMotorcycle(motorcycle);
                                }
                                case 4 ->{
                                    Bicycle bicycle = (Bicycle) vehicleManager.createVehicle(4);
                                    vehicleDb.insertBicycle(bicycle);
                                }
                            }
                        }
                        case 2 -> {
                            Driver driver = driverManager.createDriver();
                            driverDb.insertDriver(driver);
                        }
                        case 3 -> {
                            for (VehicleType vehicleType: VehicleType.values()){
                                System.out.println(vehicleType);
                            }
                            typChoice = parkManager.intChoice("Drücken Sie bitte die Fahrzeugnummer",4);
                            switch (typChoice){
                                case 1 -> {
                                    vehicles = vehicleDb.showVehicles(1);
                                    parkManager.showItems(vehicles);
                                }
                                case 2 ->{
                                    vehicles = vehicleDb.showVehicles(2);
                                    parkManager.showItems(vehicles);
                                }
                                case 3 ->{
                                    vehicles = vehicleDb.showVehicles(3);
                                    parkManager.showItems(vehicles);
                                }
                                case 4 ->{
                                    vehicles = vehicleDb.showVehicles(4);
                                    parkManager.showItems(vehicles);
                                }
                            }
                        }
                        case 4 -> {
                            drivers = driverDb.showDrivers();
                            parkManager.showItems(drivers);
                        }
                        case 5 ->{
                            Movement movement = movementManager.createMovement();
                            movementDb.insertMovement(movement);
                        }
                    }
                }else {
                    System.out.println("Geben Sie bitte eine Zahl zwischen 0 und 4 ein\n");
                }
            }
        } while (userChoice != 0);
    }
}