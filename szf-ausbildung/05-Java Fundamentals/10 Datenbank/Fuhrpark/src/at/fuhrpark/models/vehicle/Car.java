package at.fuhrpark.models.vehicle;

import at.fuhrpark.models.employee.Driver;

public class Car extends Vehicle{
    private final int numberOfSeats;
    private final String type;
    private static int totalCars = 0;
    public Car(String mark,
               String licensePlate, int manufactureYear,
               double mileage, double fuelLevel,
               int numberOfSeats, String type) {
        super(mark, licensePlate, manufactureYear, mileage, fuelLevel);
        this.numberOfSeats = numberOfSeats;
        this.type = type;
        totalCars++;
    }

    public Car(String vehicleId, String mark,
               String licensePlate, int manufactureYear,
               double mileage, double fuelLevel, int numberOfSeats, String type) {
        super(vehicleId, mark, licensePlate, manufactureYear, mileage, fuelLevel);
        this.numberOfSeats = numberOfSeats;
        this.type = type;
    }

    @Override
    public void drive(double kilometers){
        if (kilometers <= 0) {
            System.out.println("Kilometern darf nicht negative sein.\n");
            return;
        }
        double consumption = kilometers * 0.07;                      // Verbrauch berechnen (z. B. 0.1 Liter pro km → nur als Beispiel)
        if (getFuelLevel() < consumption) {
            System.out.println("Nicht genug Treibstoff zum Fahren " + kilometers + " km.\n");
            return;
        }
        setMileage(getMileage() + kilometers);
        setFuelLevel(getFuelLevel() - consumption);
        System.out.println("Wagen ist gefahren " + kilometers + " km. Kilometerstand ist " + getMileage() + " km.\n");
    }
    public int getNumberOfSeats() {
        return numberOfSeats;
    }

    public String getType() {
        return type;
    }

    public int getTotalCars() {
        return totalCars;
    }

    @Override
    public String toString() {
        return  this.getMark() + "," +
                this.getLicensePlate() + "," +
                this.getManufactureYear() + "," +
                this.getMileage() + "," +
                this.getFuelLevel() + "," +
                this.type + "," +
                this.numberOfSeats;
    }
}
