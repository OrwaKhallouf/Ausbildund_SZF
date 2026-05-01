package at.fuhrpark;

import at.fuhrpark.models.Bicycle;
import at.fuhrpark.models.Car;
import at.fuhrpark.models.Motorcycle;
import at.fuhrpark.models.Truck;
import at.fuhrpark.validity.Validity;

public class Main {
    public static void main(String[] args) {
        int userChoice;
        Validity validity = new Validity();
        String[] myMenu = {"Eine PKW einfügen drücken Sie bitte 1",
                "Ein LKW einfügen drücken Sie bitte 2",
                "Ein Motorrad einfügen drücken Sie bitte 3",
                "Ein Fahrrad einfügen drücken Sie bitte 4",
                "Programm beenden, drücken Sie bitte 0"};
        Car car = null;
        Truck truck = null;
        Motorcycle motorcycle = null;
        Bicycle bicycle = null;
        do {
            validity.myMenuList(myMenu);
            userChoice = validity.checkInt("",0,4);
            switch (userChoice) {
                case 1 -> car  = (Car) validity.createVehicle(1);
                case 2 -> truck = (Truck) validity.createVehicle(2);
                case 3 -> motorcycle = (Motorcycle) validity.createVehicle(3);
                case 4 -> bicycle = (Bicycle) validity.createVehicle(4);
            }
            if (car != null){
                System.out.println(car);
                car.drive(200);
                System.out.println(car.getMileage());
            }

        } while (userChoice != 0);
    }
}