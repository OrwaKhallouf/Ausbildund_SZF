package at.fuhrpark.models.movement;

import java.util.UUID;

public class Movement {
    private final String movementId;
    private String date;
    private double startKm;
    private double endKm;
    private String driverId;
    private String vehicleId;

    public Movement( String date, double startKm, double endKm, String driverId, String vehicleId) {
        this.movementId = UUID.randomUUID().toString();
        this.date = date;
        this.startKm = startKm;
        this.endKm = endKm;
        this.driverId = driverId;
        this.vehicleId = vehicleId;
    }

    public String getMovementId() {
        return movementId;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public double getStartKm() {
        return startKm;
    }

    public void setStartKm(double startKm) {
        this.startKm = startKm;
    }

    public double getEndKm() {
        return endKm;
    }

    public void setEndKm(double endKm) {
        this.endKm = endKm;
    }

    public String getDriverId() {
        return driverId;
    }

    public void setDriverId(String driverId) {
        this.driverId = driverId;
    }

    public String getVehicleId() {
        return vehicleId;
    }

    public void setVehicleId(String vehicleId) {
        this.vehicleId = vehicleId;
    }

    @Override
    public String toString() {
        return this.date +
                "," + this.startKm +
                "," + this.endKm +
                "," + this.driverId +
                "," + this.vehicleId;
    }
}
