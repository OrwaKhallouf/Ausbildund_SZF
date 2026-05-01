package at.accountManager.models;

import java.util.UUID;

public class Customer {
    private static int totalCustomers = 0;
    private final String idCustomer;
    private String name;
    private String surname;
    private String birthday;
    private String telefon;
    private String address;

    public Customer( String name, String surname, String birthday, String telefon, String address) {
        this.idCustomer = UUID.randomUUID().toString();;                                // Konstruktor für die Klasse
        this.name = name;
        this.surname = surname;
        this.birthday = birthday;
        this.telefon = telefon;
        this.address = address;
        totalCustomers++;
    }

    public static int getTotalCustomers() {
        return totalCustomers;
    }


    public String getIdCustomer() {
        return idCustomer;
    }


    public String getSurname() {
        return surname;
    }

    public void setSurname(String surname) {
        this.surname = surname;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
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
        return "Vorname und Nachname : " + name + " " + surname +
                "  |  " + "Geburtsdatum : " + birthday +
                "  |  " + "Telefon : " + telefon +
                "  |  " + "Adresse : " + address + "\n";
    }
}
