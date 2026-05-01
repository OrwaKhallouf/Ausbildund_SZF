package at.khallouf.validity;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

public class Validity {
    // Konstruktor für die Klasse
    public Validity(){}
    // Methode, um Integer Eingabe zu prüfen
    public boolean checkInt(String myValue){
        try {
            Integer.parseInt(myValue);
            return true;
        } catch (NumberFormatException error) {
            System.out.printf("%s \n",error);
        }
        return false;
    }
    // Methode, um Double Eingabe zu prüfen
    public boolean checkDouble(String value) {
        try {
            Double.parseDouble(value);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }
    // Methode, um Namen Eingabe zu prüfen
    public boolean checkName(String myInput){
        if (myInput.matches("[A-Za-zÄÖÜäöüß]+")) {
            return true;
        } else {
            System.out.println("Name darf nur Buchstaben enthalten\n");
        }
        return false;
    }
    public boolean checkDate(String myDate) {
        LocalDate date;
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd.MM.yyyy");
        try {
            date = LocalDate.parse(myDate, formatter);
            return true;
        } catch (DateTimeParseException error) {
            System.out.printf("Ungültiges Datum. %s\n",error);
        }
        return false;
    }
    public boolean checkPhone(String myPhone) {
        if (myPhone.matches("^\\+?[0-9 ]{6,20}$")) {
            return true;
        } else {
            System.out.println("Ungültige Telefonnummer.\n");
        }
        return false;
    }
    public boolean checkAddress(String myAddress) {
        if (myAddress.matches("^[A-Za-zÄÖÜäöüß\\s]+\\s+\\d+[a-zA-Z]?,\\s*\\d{4,5}\\s+[A-Za-zÄÖÜäöüß\\s]+$")) {
            return true;
        } else {
            System.out.println("Ungültige Adresse.\n");
        }
        return false;
    }
}