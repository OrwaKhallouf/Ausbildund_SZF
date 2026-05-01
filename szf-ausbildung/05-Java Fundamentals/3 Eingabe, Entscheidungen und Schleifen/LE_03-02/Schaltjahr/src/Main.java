import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("Schaltjahr oder nicht");                                                    // Programm Name
        Scanner userInput = new Scanner(System.in);                                                     // Scanner Objekt, um die Eingabe einzulesen
        int firstYear , secundYear =0, userChoice;
        do {                                                                                            // Schleife für Menüliste
            while (true) {
                System.out.println("Ein bestimmtes Jahr überprüfen drücken Sie bitte 1\nEine Zeitraum überprüfen drücken Sie bitte 2\n");
                if (userInput.hasNextInt()) {                                                           // Überprüfen, ob die Eingabe ganze Zahl ist
                    userChoice = userInput.nextInt();                                                   // die Eingabe in Variable speichern
                    if (userChoice == 1 || userChoice == 2) {                                           // Überprüfen, ob die Eingabe mit der Menüwahl zusammen passen
                        break;
                    } else {
                        System.out.println("Ungültige Eingabe, bitte 1 oder 2 eingeben.");
                    }                                                                                   // Fehler Meldungen, wenn die Eingabe ungültig ist
                } else {
                    System.out.println("Ungültige Eingabe, geben Sie bitte 1 oder 2\n");
                    userInput.next();
                }
            }
            while (true) {                                                                              // Schleife für die erste Eingabe
                System.out.println("Geben Sie bitte ein Jahr ein");
                if (userInput.hasNextInt()) {                                                           // Überprüfen, ob die Eingabe ganze Zahl ist
                    firstYear = userInput.nextInt();                                                    // die Eingabe in Variable speichern
                    if(firstYear > 0 && firstYear <9999){                                               // Überprüfen, ob die Eingabe gültiges Jahr ist
                        break;
                    }else{
                        System.out.println("Geben Sie bitte ein gültiges Jahr ein");
                    }                                                                                   // Fehler Meldungen, wenn die Eingabe ungültig ist
                } else {
                    System.out.println("Geben Sie bitte eine ganze Zahl ein");
                    userInput.next();
                }
            }
            if (userChoice==2) {
                while (true) {                                                                          // Schleife für die zweite Eingabe
                    System.out.println("Geben Sie bitte ein Endjahr ein");
                    if (userInput.hasNextInt()) {                                                       // Überprüfen, ob die Eingabe ganze Zahl ist
                        secundYear = userInput.nextInt();                                               // die Eingabe in Variable speichern
                        if (secundYear > 0 && secundYear < 9999 && secundYear>firstYear) {              // Überprüfen, ob die Eingabe gültiges Jahr ist
                            break;
                        } else {
                            System.out.println("Geben Sie bitte ein gültiges Jahr ein");
                        }                                                                               // Fehler Meldungen, wenn die Eingabe ungültig ist
                    } else {
                        System.out.println("Geben Sie bitte eine ganze Zahl ein");
                        userInput.next();
                    }
                }
            }                                                                                           // Überprüfen, ob Schaltjahr für erste Wahl
            if ((userChoice == 1) && ((firstYear % 4 == 0) && ((firstYear % 100 != 0) || (firstYear % 400 == 0)))) {
                System.out.printf("Das Jahr %d ist ein Schaltjahr\n", firstYear);
            } else if (userChoice == 1) {
                System.out.printf("Das Jahr %d ist kein Schaltjahr\n", firstYear);
            }else{
                for (int year = firstYear; year<=secundYear;year++){                                    // Schleife, um die Zahlen durchzuführen
                    if((year % 4 == 0) && ((year % 100 != 0) || (year % 400 == 0))){                    // Überprüfen, ob Schaltjahr für erste Wahl
                        System.out.printf("Das Jahr %d ist ein Schaltjahr\n", year);
                    }
                }
            }
            while (true) {
                System.out.println("Weiter überprüfen drücken Sie bitte 1\nProgramm beenden drücken Sie bitte 0\n");
                if (userInput.hasNextInt()) {
                    userChoice = userInput.nextInt();
                    if (userChoice == 1 || userChoice == 0) {
                        break;
                    }
                }else{
                    System.out.println("Geben Sie bitte 1 oder 0 ein");
                    userInput.next();
                }
            }
        }while (userChoice == 1);
    }
}