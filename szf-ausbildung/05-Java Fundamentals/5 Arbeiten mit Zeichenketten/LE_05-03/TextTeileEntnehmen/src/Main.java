import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("Artikelbezeichnung und Besteller*in entnehmen");                        // Programm Name
        Scanner userInput = new Scanner(System.in);                         // Scanner Objekt, um die Eingabe einzulesen
        int userChoice;
        do {                                                                // Schleife für gesamt Programm
            String input;
            while (true){                                                   // Schleife für die Eingabe
                System.out.println("Geben Sie bitte einen Artikel ein z.b.( Artikel[Artikelbezeichnung]wurde bestelle von[Besteller*in] )");
                if (userInput.hasNext()) {                                  // Überprüfen, ob die Eingabe einen Text ist
                    input = userInput.nextLine().trim();                    // die Eingabe in Variable speichern
                    if (input.contains("[") && input.contains("]")) {       // Überprüfen, ob die Klammern vorhanden sind
                        break;
                    }else{
                        System.out.println("Ungültige Eingabe");
                    }
                }else {
                    System.out.println("Ungültige Eingabe");
                    userInput.next();
                }
            }
            List<String> inhalte = new ArrayList<>();                       // Liste von Strings erstellen
            int start = 0;
            while ((start = input.indexOf('[', start)) != -1) {         // Der Inhalt zwischen die Klammern suchen
                int end = input.indexOf(']', start);
                if (end != -1) {
                    String inhalt = input.substring(start + 1, end);        // Teilstring zwischen den Klammern ausschneiden
                    inhalte.add(inhalt);                                    // Inhalt in der Liste speichern
                    start = end + 1;                                        // weiter nach der schließenden Klammer suchen
                } else {
                    break;                                                  // keine schließende Klammer mehr gefunden
                }
            }
            if (inhalte.size() >= 2) {                                      // Inhalt ausgeben
                System.out.printf("Artikelbezeichnung : %s\nBesteller*in       : %s\n",
                        inhalte.get(0), inhalte.get(1));
            } else {
                System.out.println("Fehler: Es wurden nicht genügend Informationen gefunden!");
            }
            while (true) {                                                  // Schleife für die neustart Abfrage
                System.out.println("Weiter Umwandeln drücken Sie bitte 1\nProgramm beenden drücken Sie bitte 0\n");
                if (userInput.hasNextInt()) {                               // Überprüfen, ob die Eingabe Integer ist
                    userChoice = userInput.nextInt();                       // Die Eingabe in Variable speichern
                    if (userChoice == 1 || userChoice == 0) {               // Überprüfen, ob die Eingabe ein von den richtigen Werten
                        break;
                    }
                }else{
                    System.out.println("Geben Sie bitte 1 oder 0 ein");     // Fehlermeldung bei falsche Eingabe
                    userInput.next();                                       // Buffer entleeren
                }
            }
        }while (userChoice == 1);
    }
}