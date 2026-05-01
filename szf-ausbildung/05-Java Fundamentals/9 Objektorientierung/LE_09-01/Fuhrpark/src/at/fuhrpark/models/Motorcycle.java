package at.fuhrpark.models;

public class Motorcycle extends Vehicle{
    private final String motorcycleType;
    private int totalMotorcycles = 0;

    public Motorcycle(String mark,
                      String licensePlate, int manufactureYear,
                      double mileage, double fuelLevel, String motorcycleType) {
        super(mark, licensePlate, manufactureYear, mileage, fuelLevel);
        this.motorcycleType = motorcycleType;
        totalMotorcycles++;
    }
    @Override
    public void drive(double kilometers){
        if (kilometers <= 0) {
            System.out.println("Kilometer darf nicht negative sein.\n");
            return;
        }
        double consumption = kilometers * 0.04;                      // Verbrauch berechnen (z. B. 0.1 Liter pro km → nur als Beispiel)
        if (getFuelLevel() < consumption) {
            System.out.println("Nicht genug Treibstoff zum Fahren " + kilometers + " km.\n");
            return;
        }
        setMileage(getMileage() + kilometers);
        setFuelLevel(getFuelLevel() - consumption);
        System.out.println("Motorrad ist gefahren " + kilometers + " km. Kilometerstand ist " + getMileage() + " km.\n");
    }
    public String getMotorcycleType() {
        return motorcycleType;
    }

    public int getTotalMotorcycles() {
        return totalMotorcycles;
    }

    @Override
    public String toString() {
        return "at.fuhrpark.module.Motorcycle{" +
                "mark='" + getMark() + '\'' +
                ", licensePlate='" + getLicensePlate() + '\'' +
                ", year=" + getManufactureYear() +
                ", mileage=" + getMileage() +
                ", fuelLevel=" + getFuelLevel() +
                ", type='" + motorcycleType + '\'' +
                '}';
    }
}
