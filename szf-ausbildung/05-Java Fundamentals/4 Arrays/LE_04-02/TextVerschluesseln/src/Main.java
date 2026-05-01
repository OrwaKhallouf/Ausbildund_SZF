import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("Text Verschlüsseln");                           // Programm Name
        Scanner userInput = new Scanner(System.in);                         // Scanner Objekt, um die Eingabe einzulesen
        int userChoice;
        do {                                                                // Schleife für gesamt Programm
            char[] myInput;
            int key;
            while (true){                                                   // Schleife für die erste Eingabe
                System.out.println("Geben Sie bitte einen Text ein");
                if (userInput.hasNextLine()) {                              // Überprüfen, ob die Eingabe einen Text ist
                    myInput = userInput.nextLine().toCharArray();           // die Eingabe in Array speichern
                    break;                                                  // Schleife beenden
                }
            }
            while (true){                                                   // Schleife für die zweite Eingabe
                System.out.println("Geben Sie bitte eine Zahl ein");
                if (userInput.hasNextInt()) {                               // Überprüfen, ob die Eingabe einen Text ist
                    key = userInput.nextInt();                              // die Eingabe in Variable speichern
                    if (key > 1) {                                          // Überprüfen, ob die Eingabe grösser als 1
                        break;
                    }else {
                        System.out.println("Geben Sie bitte eine Zahl ein, die grösser als 1 ");
                    }                                                       // Fehlermeldungen bei falscher Eingabe
                }else {
                    System.out.println("Geben Sie bitte eine ganze Zahl ein");
                    userInput.next();
                }
            }
            char[]code = new char[myInput.length];                          // Neuer Array, der die gleiche länge wie die eingabe hat
            for (int i = 0;i < myInput.length;i++) {                        //  Schleife über alle Zeichen des Textes
                char mark = myInput[i];                                     // Aktuelle Zeichen in einer Variable speichern
                if (mark >= 'A' && mark <= 'Z') {                           // Überprüfen, ob das Zeichen ein Großbuchstabe ist(ASCII 65 bis 90)
                    int originalInput = mark - 'A';                         // Position des Buchstabens im Alphabet berechnen
                    int newInput = (originalInput + key) % 26;              // Neue Position des Buchstabens im Alphabet berechnen
                    code[i] = (char) ('A' + newInput);                      // Buchstaben in neue Position setzen
                } else if (mark >= 'a' && mark <= 'z') {                    // Überprüfen, ob das Zeichen ein Kleinbuchstabe ist(ASCII 97 bis 122)
                    int originalInput = mark - 'a';                         // Position des Buchstabens im Alphabet berechnen
                    int newInput = (originalInput + key) % 26;              // Neue Position des Buchstabens im Alphabet berechnen
                    code[i] = (char) ('a' + newInput);                      // Buchstaben in neue Position setzen
                } else {
                    code[i] = mark;                                         // Andere Zeichen gleich bleiben
                }
            }
            System.out.println("Verschlüsselter Text: ");
            for (char ch:code){
                System.out.print(ch);
            }
            System.out.println();
            while (true) {                                                  // Schleife für die neustart Abfrage
                System.out.println("Weiter verschlüsseln drücken Sie bitte 1\nProgramm beenden drücken Sie bitte 0\n");
                if (userInput.hasNextInt()) {                               // Überprüfen, ob die Eingabe Integer ist
                    userChoice = userInput.nextInt();                       // Die Eingabe in Variable speichern
                    if (userChoice == 1 || userChoice == 0) {               // Überprüfen, ob die Eingabe ein von den richtigen Werten
                        break;
                    }
                }else{
                    System.out.println("Geben Sie bitte 1 oder 0 ein");     // Fehlermeldung bei falsche Eingabe
                    userInput.next();                                       // Büffer entleeren
                }
            }
        }while (userChoice == 1);
    }
}