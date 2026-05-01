package at.fuhrpark.models;

public abstract class Vehicle {
    private static int totalVehicle = 0;
    private String mark;
    private String licensePlate;
    private int manufactureYear;
    private double mileage;
    private double fuelLevel;

    public Vehicle(String mark,
                   String licensePlate, int manufactureYear,
                   double mileage, double fuelLevel ) {
        this.mark = mark;
        this.licensePlate = licensePlate;
        this.manufactureYear = manufactureYear;
        this.mileage = mileage;
        this.fuelLevel = fuelLevel;
        totalVehicle++;
    }
    public abstract void drive(double kilometers);

    public void refuel(double amount){
        if (amount <= 0) {
            System.out.println("Menge darf nicht negative sein\n");
            return;
        }
        fuelLevel += amount;
        System.out.println("Getankt " + amount + " liter. Treibstoffmenge ist " + fuelLevel + " liters.\n");
    }
    public static int getTotalVehicle() {
        return totalVehicle;
    }

    public String getMark() {
        return mark;
    }

    public void setMark(String mark) {
        this.mark = mark;
    }

    public String getLicensePlate() {
        return licensePlate;
    }

    public void setLicensePlate(String licensePlate) {
        this.licensePlate = licensePlate;
    }

    public int getManufactureYear() {
        return manufactureYear;
    }

    public void setManufactureYear(int manufactureYear) {
        this.manufactureYear = manufactureYear;
    }

    public double getMileage() {
        return mileage;
    }

    public void setMileage(double mileage) {
        this.mileage = mileage;
    }

    public double getFuelLevel() {
        return fuelLevel;
    }

    public void setFuelLevel(double fuelLevel) {
        this.fuelLevel = fuelLevel;
    }

    @Override
    public String toString() {
        return "at.fuhrpark.module.Vehicle{" +
                "mark='" + mark + '\'' +
                ", licensePlate='" + licensePlate + '\'' +
                ", manufactureYear=" + manufactureYear +
                ", mileage=" + mileage +
                ", fuelLevel=" + fuelLevel +
                '}';
    }
}
