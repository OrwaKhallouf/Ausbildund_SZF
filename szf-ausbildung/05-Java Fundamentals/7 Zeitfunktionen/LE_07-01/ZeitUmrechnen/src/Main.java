import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("Zeiten Umrechnen");                                 // Programm Name
        Check check = new Check();                                              // Objekt auf Check Klasse, um Methoden zu verwenden
        Scanner userInput = new Scanner(System.in);                             // Scanner Objekt. um die Eingabe einzulesen
        DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("dd.MM.yyyy");
        int choice;
        do {                                                                    // Schleife für gesamt Programm
            while (true){                                                       // Menü Schleife
                choice = check.intCheck("Arbeitszeit umrechnen drücken Sie bitte 1\nLieferungszeit umrechnen drücken Sie bitte 2\n");
                if (choice == 1 || choice == 2){
                    break;
                }else {
                    System.out.println("Geben Sie bitte 1 oder 0 ein\n");
                }
            }
            if(choice == 1) {                                                   // Arbeitszeit berechnen
                LocalTime start;                                                // Datum in Variable speichern
                while (true) {
                    System.out.println("Geben Sie bitte Arbeitszeit Beginn ein (SS:MM)\n");
                    String input = userInput.nextLine();                        // Eingabe in Variable speichern
                    if (check.isValidTime(input)) {                             // Eingabe Validieren
                        start = LocalTime.parse(input);                         // Eingabe als Datum speichern
                        break;
                    } else {
                        System.out.println("Ungültige Eingabe\n");
                    }
                }
                LocalTime end;                                                  // Datum in Variable speichern
                while (true) {
                    System.out.println("Geben Sie bitte Arbeitszeit Ende ein (SS:MM)\n");
                    String input = userInput.nextLine();                        // Eingabe in Variable speichern
                    if (check.isValidTime(input)) {                             // Eingabe Validieren
                        end = LocalTime.parse(input);                           // Eingabe als Datum speichern
                        break;
                    } else {
                        System.out.println("Ungültige Eingabe\n");
                    }
                }
                Duration dauer = Duration.between(start, end);                  // Arbeitszeit berechnen
                System.out.println("Gearbeitete Zeit :" + dauer.toHours() + " Stunden " + (dauer.toMinutes() % 60) + " Minuten\n");
            }else {
                LocalDate ordered;                                              // Datum in Variable speichern
                while (true) {
                    System.out.println("Geben Sie bitte Bestelldatum ein (TT.MM.JJJJ)\n");
                    String input = userInput.nextLine();                        // Eingabe in Variable speichern
                    if (check.isValidDate(input)) {                             // Eingabe Validieren
                        ordered = LocalDate.parse(input, dateFormatter);        // Eingabe als Datum speichern
                        break;
                    } else {
                        System.out.println("Ungültige Eingabe\n");
                    }
                }
                LocalDate delivery;                                             // Datum in Variable speichern
                while (true) {
                    System.out.println("Geben Sie bitte Auslieferungsdatum ein (TT.MM.JJJJ)\n");
                    String input = userInput.nextLine();                        // Eingabe in Variable speichern
                    if (check.isValidDate(input)) {                             // Eingabe Validieren
                        delivery = LocalDate.parse(input, dateFormatter);       // Eingabe als Datum speichern
                        break;
                    } else {
                        System.out.println("Ungültige Eingabe\n");
                    }
                }
                long deliveryDauer = ChronoUnit.DAYS.between(ordered, delivery);// auslieferung berechnen
                System.out.println("Dauer des Vorgangs: " + deliveryDauer + " Tage\n");
            }
            while (true){
              choice = check.intCheck("Weiter umrechnen drücken Sie bitte 1\nProgramm beenden drücken Sie bitte 0\n");
                if (choice == 1 || choice == 0){
                    break;
                }else {
                    System.out.println("Geben Sie bitte 1 oder 0 ein\n");
                }
            }
        }while (choice == 1);
    }
}