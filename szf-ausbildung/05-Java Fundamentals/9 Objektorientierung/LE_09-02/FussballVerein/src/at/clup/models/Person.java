package at.clup.models;

import java.util.UUID;

public abstract class Person {
    private  static int totalPersons = 0;
    private final String personId;
    private String name;
    private String surname;
    private String birthday;
    private String telefon;
    private String address;

    public Person(String name, String surname, String birthday, String telefon, String address) {
        this.personId = UUID.randomUUID().toString();
        this.name = name;
        this.surname = surname;
        this.birthday = birthday;
        this.telefon = telefon;
        this.address = address;
        totalPersons++;
    }

    public Person(String personId, String name, String surname, String birthday, String telefon, String address) {
        this.personId = personId;
        this.name = name;
        this.surname = surname;
        this.birthday = birthday;
        this.telefon = telefon;
        this.address = address;
    }

    public String getPersonId() {
        return personId;
    }

    public static int getTotalPersons() {
        return totalPersons;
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
        return String.format(
                "Name: %s %s%nGeburtstag: %s%nTelefon: %s%nAdresse: %s",
                name, surname, birthday, telefon, address
        );
    }

}
