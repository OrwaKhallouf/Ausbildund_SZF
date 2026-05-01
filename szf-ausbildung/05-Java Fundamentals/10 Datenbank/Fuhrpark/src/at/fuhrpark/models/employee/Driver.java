package at.fuhrpark.models.employee;

import java.util.UUID;

public class Driver {
    private  static int totalDriver = 0;
    private final String driverId;
    private String name;
    private String surname;
    private String birthday;
    private String telefon;
    private String address;

    public Driver(String name, String surname, String birthday, String telefon, String address) {
        this.driverId = UUID.randomUUID().toString();
        this.name = name;
        this.surname = surname;
        this.birthday = birthday;
        this.telefon = telefon;
        this.address = address;
        totalDriver ++;
    }

    public Driver(String driverId, String name, String surname, String birthday, String telefon, String address) {
        this.driverId = driverId;
        this.name = name;
        this.surname = surname;
        this.birthday = birthday;
        this.telefon = telefon;
        this.address = address;
    }

    public static int getTotalDriver() {
        return totalDriver;
    }

    public String getDriverId() {
        return driverId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSurname() {
        return surname;
    }

    public void setSurname(String surname) {
        this.surname = surname;
    }

    public String getBirthday() {
        return birthday;
    }

    public void setBirthday(String birthday) {
        this.birthday = birthday;
    }

    public String getTelefon() {
        return telefon;
    }

    public void setTelefon(String telefon) {
        this.telefon = telefon;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    @Override
    public String toString() {
        return this.name + "," + this.surname + "," + this.birthday + "," + this.address + "," + this.telefon;
    }
}
