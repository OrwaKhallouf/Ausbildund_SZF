import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("Farben Umwandeln");                             // Programm Name
        Scanner userInput = new Scanner(System.in);                         // Scanner Objekt, um die Eingabe einzulesen
        int userChoice;
        do {                                                                // Schleife für gesamt Programm
            String colorCode;
            while (true){                                                   // Schleife für die Eingabe
                System.out.println("Geben Sie bitte eine Farbencode ein z.b.(FFAA00)");
                if (userInput.hasNext()) {                                  // Überprüfen, ob die Eingabe einen Text ist
                    colorCode = userInput.nextLine().toUpperCase();         // die Eingabe in Variable speichern
                    if (colorCode.trim().length() == 6) {                   // Überprüfen, ob die Länge passt
                        break;
                    }else{
                        System.out.println("Ungültiger Farbencode");        // Fehlermeldungen bei falscher Eingabe
                    }
                }else {
                    System.out.println("Ungültiger Farbencode");
                    userInput.next();                                       // Buffer entleeren
                }
            }                                                               //String code aufteilen und jeder Teil auf Decimal umwandeln
            int red = Integer.parseInt(colorCode.substring(0, 2), 16);
            int green = Integer.parseInt(colorCode.substring(2, 4), 16);
            int blue = Integer.parseInt(colorCode.substring(4, 6), 16);
            System.out.println("RGB: (" + red + ", " + green + ", " + blue + ")");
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