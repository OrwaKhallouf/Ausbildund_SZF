package at.fuhrpark.operations;

import at.fuhrpark.models.vehicle.Bicycle;
import at.fuhrpark.models.vehicle.Car;
import at.fuhrpark.models.vehicle.Motorcycle;
import at.fuhrpark.models.vehicle.Truck;
import at.khallouf.validity.Validity;

import java.util.Scanner;

public class VehicleManager {
    Scanner scanner = new Scanner(System.in);
    Validity validity = new Validity();

    public VehicleManager() {
    }
    public boolean checkLicensePlate(String myValue){
        return myValue.length() > 5;
    }
    public Object createVehicle(int myChoice){
        String[] myVehicleArray = {"Geben Sie bitte die Marke ein\n",
                "Geben Sie bitte die Kennzeichen ein\n",
                "Geben Sie bitte das Baujahr ein\n",
                "Geben Sie Bitte den Kilometerstand ein z.b(2344,34)",
                "Geben Sie Bitte den Triebstoffstand ein z.b(23,34)",
                "Geben Sie bitte die Sitze anzahl ein\n",
                "Geben Sie bitte die Fahrzeugtyp ein\n",
                "Geben Sie Bitte die Kapazität ein z.b(2344,34)",
                "Geben Sie bitte die Motorradtyp ein\n",
                "Geben Sie bitte die Gänge anzahl ein\n"};
        String mark = null,
                licensePlate = null,
                typeCar,
                typeMotorcycle;
        int manufactureYear = 0, numberOfSeats, numberOfGears;
        double mileage = 0, fuelLevel = 0, capacity;
        int i = 0;
        do {
            System.out.println(myVehicleArray[i]);
            String myVehicleText = scanner.nextLine();
            if (!myVehicleText.isEmpty()) {
                boolean valid = false;
                switch (i) {
                    case 0 -> {
                        valid = validity.checkName(myVehicleText);
                        if (valid) mark = myVehicleText;
                    }
                    case 1 -> {
                        valid = checkLicensePlate(myVehicleText);
                        if (valid) licensePlate = myVehicleText;
                    }
                    case 2 -> {
                        valid = validity.checkInt(myVehicleText);
                        if (valid) manufactureYear = Integer.parseInt(myVehicleText);
                    }
                    case 3 -> {
                        valid = validity.checkDouble(myVehicleText);
                        if (valid) mileage = Double.parseDouble(myVehicleText);
                    }
                    case 4 -> {
                        if (myChoice == 4){
                            fuelLevel = 0;
                            valid = true;
                        }else {
                            valid = validity.checkDouble(myVehicleText);
                            if (valid) fuelLevel = Double.parseDouble(myVehicleText);
                        }
                    }
                }
                if (valid) {
                    i++;
                }
            }
        }while (i < myVehicleArray.length - 5);
        Object object = null;
        String myText;
        switch (myChoice){
            case 1 ->{
                while (true){
                    System.out.println(myVehicleArray[5]);
                    myText = scanner.nextLine();
                    if (validity.checkInt(myText)){
                        numberOfSeats = Integer.parseInt(myText);
                        break;
                    }
                }
                while (true){
                    System.out.println(myVehicleArray[6]);
                    myText = scanner.nextLine();
                    if (validity.checkName(myText)){
                        typeCar = myText;
                        break;
                    }
                }
                object = new Car(mark,licensePlate,manufactureYear,mileage,fuelLevel,numberOfSeats,typeCar);
            }
            case 2 ->{
                while (true) {
                    System.out.println(myVehicleArray[7]);
                    myText = scanner.nextLine();
                    if (validity.checkDouble(myText)) {
                        capacity = Double.parseDouble(myText);
                        break;
                    }
                }
                object = new Truck(mark,licensePlate,manufactureYear,mileage,fuelLevel,capacity);
            }
            case 3 ->{
                while (true){
                    System.out.println(myVehicleArray[8]);
                    myText = scanner.nextLine();
                    if (validity.checkName(myText)){
                        typeMotorcycle = myText;
                        break;
                    }
                }
                object = new Motorcycle(mark,licensePlate,manufactureYear,mileage,fuelLevel,typeMotorcycle);
            }
            case 4 ->{
                while (true){
                    System.out.println(myVehicleArray[9]);
                    myText = scanner.nextLine();
                    if (validity.checkInt(myText)){
                        numberOfGears = Integer.parseInt(myText);
                        break;
                    }
                }
                object = new Bicycle(mark,licensePlate,manufactureYear,mileage,numberOfGears);
            }
        }
        return object;
    }
}
