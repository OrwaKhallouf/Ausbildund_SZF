package at.fuhrpark.models.vehicle;

import at.fuhrpark.models.employee.Driver;

public class Bicycle extends Vehicle{
    private final int numberOfGears;
    private static int totalBicycles = 0;

    public Bicycle(String vehicleId, String mark, String licensePlate, int manufactureYear, double mileage, int numberOfGears) {
        super(vehicleId, mark, licensePlate, manufactureYear, mileage,0);
        this.numberOfGears = numberOfGears;
    }

    public Bicycle(String mark,
                   String licensePlate, int manufactureYear,
                   double mileage, int numberOfGears) {
        super(mark, licensePlate, manufactureYear, mileage, 0);
        this.numberOfGears = numberOfGears;
        totalBicycles++;
    }
    @Override
    public void drive(double kilometers) {
        if (kilometers <= 0) {
            System.out.println("Kilometer darf nicht negative sein.\n");
            return;
        }
        setMileage(getMileage() + kilometers);
        System.out.println("Fahrrad ist gefahren " + kilometers + " km. Kilometerstand: " + getMileage() + "\n");
    }

    @Override
    public void refuel(double amount) {
        System.out.println("Fahrrad braucht keinen Treibstoff.\n");
    }

    public int getNumberOfGears() {
        return numberOfGears;
    }

    public int getTotalBicycles() {
        return totalBicycles;
    }
    
    @Override
    public String toString() {
        return this.getMark() + "," +
                this.getLicensePlate() + "," +
                this.getManufactureYear() + "," +
                this.getMileage() + "," +
                this.numberOfGears;
    }
}
