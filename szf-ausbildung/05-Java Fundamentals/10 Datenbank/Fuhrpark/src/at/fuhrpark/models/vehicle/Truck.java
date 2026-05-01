package at.fuhrpark.models.vehicle;

import at.fuhrpark.models.employee.Driver;

public class Truck extends Vehicle{
    private final double capacity;
    private static int totalTrucks = 0;

    public Truck(String vehicleId, String mark, String licensePlate, int manufactureYear, double mileage, double fuelLevel, double capacity) {
        super(vehicleId, mark, licensePlate, manufactureYear, mileage, fuelLevel);
        this.capacity = capacity;
    }

    public Truck(String mark,
                 String licensePlate, int manufactureYear,
                 double mileage, double fuelLevel, double capacity) {
        super(mark, licensePlate, manufactureYear, mileage, fuelLevel);
        this.capacity = capacity;
        totalTrucks++;
    }
    @Override
    public void drive(double kilometers){
        if (kilometers <= 0) {
            System.out.println("Kilometern darf nicht negative sein.\n");
            return;
        }
        double consumption = kilometers * 0.2;                      // Verbrauch berechnen (z. B. 0.1 Liter pro km → nur als Beispiel)
        if (getFuelLevel() < consumption) {
            System.out.println("Nicht genug Treibstoff zum Fahren " + kilometers + " km.\n");
            return;
        }
        setMileage(getMileage() + kilometers);
        setFuelLevel(getFuelLevel() - consumption);
        System.out.println("Wagen ist gefahren " + kilometers + " km. Kilometerstand ist " + getMileage() + " km.\n");
    }
    public double getCapacity() {
        return capacity;
    }

    public int getTotalTrucks() {
        return totalTrucks;
    }

    @Override
    public String toString() {
        return this.getMark() + "," +
                this.getLicensePlate() + "," +
                this.getManufactureYear() + "," +
                this.getMileage() + "," +
                this.getFuelLevel() + "," +
                this.capacity;
    }
}
