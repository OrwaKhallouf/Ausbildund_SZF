package at.fuhrpark.operations;

import at.fuhrpark.datenBank.DriverDb;
import at.fuhrpark.datenBank.VehicleDb;
import at.fuhrpark.models.employee.Driver;
import at.fuhrpark.models.movement.Movement;
import at.fuhrpark.models.vehicle.*;
import at.khallouf.validity.Validity;

import java.util.List;
import java.util.Scanner;

public class MovementManager {
    Scanner scanner = new Scanner(System.in);
    Validity validity = new Validity();
    ParkManager parkManager = new ParkManager();
    VehicleDb vehicleDb = new VehicleDb();
    DriverDb driverDb = new DriverDb();

    public MovementManager() {
    }
    public Movement createMovement(){

        String[] myMovementArray = {"Geben Sie bitte ein Datum ein\n",
                "Geben Sie bitte vor Fahrt Kilometerstand ein\n",
                "Geben Sie bitte nach Fahrt Kilometerstand ein\n"
        };
        List<Driver> drivers;
        List<Object> vehicles;
        String date = null, driverId, vehicleId = null;
        double startKm = 0, endKm = 0;
        int i = 0, userChoice, typChoice;
        do {
            System.out.println(myMovementArray[i]);
            String myText = scanner.nextLine();
            if (!myText.isEmpty()) {
                boolean valid = false;
                switch (i) {
                    case 0 -> {
                        valid = validity.checkDate(myText);
                        if (valid) date = myText;
                    }
                    case 1 -> {
                        valid = validity.checkDouble(myText);
                        if (valid) startKm = Double.parseDouble(myText);
                    }
                    case 2 -> {
                        valid = validity.checkDouble(myText);
                        if (valid) endKm = Double.parseDouble(myText);
                    }
                }
                if (valid) {
                    i++;
                }

            }
        }while (i < myMovementArray.length);

        do {
            drivers = driverDb.showDrivers();
            parkManager.showItems(drivers);
            userChoice = parkManager.intChoice("Wählen Die bitte Fahrer*innen Nummer",drivers.size());
        } while (userChoice > drivers.size() + 1);

        driverId = drivers.get(userChoice - 1).getDriverId();
        System.out.println(driverId);

        for (VehicleType vehicleType: VehicleType.values()){
            System.out.println(vehicleType);
        }
        typChoice = parkManager.intChoice("Wählen Sie bitte Fahrzeug Type Nummer",4);
        switch (typChoice){
            case 1 -> {
                vehicles = vehicleDb.showVehicles(1);
                parkManager.showItems(vehicles);
                userChoice = parkManager.intChoice("Wählen Die bitte Fahrzeug Nummer",vehicles.size());
                vehicleId = ((Car) vehicles.get(userChoice - 1)).getVehicleId();
            }
            case 2 ->{
                vehicles = vehicleDb.showVehicles(2);
                parkManager.showItems(vehicles);
                userChoice = parkManager.intChoice("Wählen Die bitte Fahrzeug Nummer",vehicles.size());
                vehicleId = ((Truck) vehicles.get(userChoice - 1)).getVehicleId();
            }
            case 3 ->{
                vehicles = vehicleDb.showVehicles(3);
                parkManager.showItems(vehicles);
                userChoice = parkManager.intChoice("Wählen Die bitte Fahrzeug Nummer",vehicles.size());
                vehicleId = ((Motorcycle) vehicles.get(userChoice - 1)).getVehicleId();
            }
            case 4 ->{
                vehicles = vehicleDb.showVehicles(4);
                parkManager.showItems(vehicles);
                userChoice = parkManager.intChoice("Wählen Die bitte Fahrzeug Nummer",vehicles.size());
                vehicleId = ((Bicycle) vehicles.get(userChoice - 1)).getVehicleId();
            }
        }
        return new Movement(date,startKm,endKm,driverId,vehicleId);
    }
}
