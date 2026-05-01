import java.util.Scanner;                                           // Java util importieren
public class Main {                                                 // Haupt Class
    public static void main(String[] args) {
        Scanner userInput = new Scanner(System.in);                 // Neu Scanner Objeckt, um der Benutzer eingabe einzulesen
        System.out.println("Geben Sie Bitte Ihr Vorname ein:\n");   // Der Benutzer fordern etwas einzugeben
        String firstName = userInput.nextLine();                             // Die Benutzereingabe in String Variable speichern
        System.out.println("Geben Sie Bitte Ihr Nachname ein:\n");
        String familyName = userInput.nextLine();
        System.out.printf("Ihr Vollname ist: %s %s", firstName, familyName); // Die gespeicherte Eingaben zeigen
    }
}