import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("Eingaben überprüfen");
        Scanner userInput = new Scanner(System.in);                             // Scanner Object, um die eingaben einzulesen
        String description, checkPrice;
        int quantity, userChoice;
        float price;
        do
        {                                                                       // While Schleife, um das gesamte Programm zu wiederholen
            while (true) {                                                      // While Schleife, um die erste Eingabe zu wiederholen
                System.out.println("Geben Sie bitte eine Bezeichnung ein");
                if (userInput.hasNextLine()) {                                  // Prüfen, ob der Benutzer etwas eingegeben hat
                    description = userInput.nextLine();                         // Die Eingabe in Variable speichern
                    if (!description.isBlank()) {                                 // Überprüfen, ob die Eingabe nicht nur Leerzeichen enthält
                        break;
                    } else {                                                     // Fehlermeldung bei falsche Eingabe
                        System.out.println("Die Eingabe darf nicht nur Leerzeichen sein");
                    }
                } else {                                                        // Fehlermeldung bei falsche Eingabe
                    System.out.println("Geben Sie bitte eine gültige Bezeichnung ein");
                }
            }
            while (true) {                                                      // While Schleife, um die zweite Eingabe zu wiederholen
                System.out.println("Geben Sie bitte eine Stückzahl ein");
                if (userInput.hasNextInt()) {                                   // Prüfen, ob die Eingabe Integer ist
                    quantity = userInput.nextInt();                             // Die Eingabe in Variable speichern
                    userInput.nextLine();                                       // puffer leeren
                    break;
                } else {                                                        // Fehlermeldung bei falsche Eingabe
                    System.out.println("Geben Sie bitte nur ganze Zahl ein");
                    userInput.nextLine();                                       // puffer leeren
                }
            }
            while (true) {                                                      // While Schleife, um die dritte Eingabe zu wiederholen
                System.out.println("Geben Sie bitte einen Preis ein z.b (20,00)");
                if (userInput.hasNextLine()) {                                  // Prüfen, ob der Benutzer etwas eingegeben hat
                    checkPrice = userInput.nextLine();                          // Die Eingabe in Variable speichern
                    if (checkPrice.contains(",")) {                              // Prüfen, ob die Eingabe (.) enthält
                        price = Float.parseFloat(checkPrice.replace(",", "."));                   // Die String Eingabe zu Float umwandeln
                        break;
                    } else {                                                     // Fehlermeldung bei falsche Eingabe
                        System.out.println("Geben Sie bitte nur Kommazahl ein z.b.(1,23)");
                    }
                } else {                                                        // Fehlermeldung bei falsche Eingabe
                    System.out.println("Geben Sie bitte nur Kommazahl ein z.b.(1,23)");
                }
            }                                                                   // Die Eingaben zeigen
            System.out.printf("Bezeichnung : %s\nStückzahl : %d\nEinzelpreis :%.2f\n", description, quantity, price);
            while (true) {
                System.out.println("""
                        Noch einmal Eingaben überprüfen drücken Sie bitte 1
                        Programm beenden drücken Sie bitte 0
                        """);
                if (userInput.hasNextInt()) {
                    userChoice = userInput.nextInt();                           // Die Eingabe in Variable speichern
                    userInput.nextLine();                                       // puffer leeren
                    if (userChoice == 1 || userChoice == 0) break;
                    else System.out.println("Geben Sie bitte 0 oder 1 ein");
                }
            }
        } while (userChoice != 0);
    }
}