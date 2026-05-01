package at.fuhrpark.validity;

import at.fuhrpark.models.Bicycle;
import at.fuhrpark.models.Car;
import at.fuhrpark.models.Motorcycle;
import at.fuhrpark.models.Truck;

import java.util.Scanner;

public class Validity {
    Scanner scanner = new Scanner(System.in);
    int userInputInt;
    String userInputStr;
    public Validity(){}
    public void myMenuList(String[] items){
        for (String item : items) {
            System.out.println(item + "\n");
        }
    }
    public int checkInt(String myInput, int myFirstValue, int mySecondValue){
        while (true){
            System.out.println(myInput);
            if (this.scanner.hasNextInt()){
                this.userInputInt = scanner.nextInt();
                scanner.nextLine();
                if (this.userInputInt <= myFirstValue && this.userInputInt >= mySecondValue){
                    break;
                }else{
                    System.out.printf("Ungültige Eingabe, die Zahl muss zwischen %d und %d sein\n",myFirstValue, mySecondValue);
                }
            }else{
                System.out.println("Ungültige Eingabe, geben Sie bitte nur eine ganze Zahl ein\n");
                scanner.nextLine();
            }
        }
        return userInputInt;
    }
    public String checkDouble(String myValue){
        while (true){
            System.out.println(myValue);
            if (this.scanner.hasNextDouble()){
                userInputStr = String.valueOf(this.scanner.nextDouble()).replace(".",",");
                break;
            }else{
                System.out.println("Ungültige Eingabe, geben Sie bitte eine Zahl ein z.B(1,00)\n");
                scanner.nextLine();
            }
        }
        return userInputStr;
    }
    public String checkText(String myInput){
        while (true){
            System.out.println(myInput);
            String input = scanner.nextLine().strip();
            if (! input.isEmpty()){
                this.userInputStr = input;
                break;
            }else{
                System.out.println("Ungültige Eingabe\n");
            }
        }
        return userInputStr;
    }
    public Object createVehicle(int myChoice){
        String mark = checkText("Geben Sie bitte die Marke ein\n");
        String licensePlate = checkText("Geben Sie bitte die Kennzeichen ein\n");
        int manufactureYear = checkInt("Geben Sie bitte das Baujahr ein\n",1900,2026);
        double mileage = Double.parseDouble(checkDouble("Geben Sie Bitte den Kilometerstand ein z.b(2344,34)"));
        double fuelLevel = 0;
        if (myChoice != 4){
             fuelLevel = Double.parseDouble(checkDouble("Geben Sie Bitte den Triebstoffstand ein z.b(23,34)"));
        }
        Object object = null;
        switch (myChoice){
            case 1 ->{
                int numberOfSeats = checkInt("Geben Sie bitte die Sitze anzahl ein\n",2,10);
                String type = checkText("Geben Sie bitte die Fahrzeugtyp ein\n");
                object = new  Car(mark,licensePlate,manufactureYear,mileage,fuelLevel,numberOfSeats,type);
            }
            case 2 ->{
                double capacity = Double.parseDouble(checkDouble("Geben Sie Bitte die Kapazität ein z.b(2344,34)"));
                object = new  Truck(mark,licensePlate,manufactureYear,mileage,fuelLevel,capacity);
            }
            case 3 ->{
                String type = checkText("Geben Sie bitte die Motorradtyp ein\n");
                object = new Motorcycle(mark,licensePlate,manufactureYear,mileage,fuelLevel,type);
            }
            case 4 ->{
                int numberOfGears = checkInt("Geben Sie bitte die Gänge anzahl ein\n",1,42);
                object = new Bicycle(mark,licensePlate,manufactureYear,mileage,numberOfGears);
            }
        }
        return object;
    }
}
