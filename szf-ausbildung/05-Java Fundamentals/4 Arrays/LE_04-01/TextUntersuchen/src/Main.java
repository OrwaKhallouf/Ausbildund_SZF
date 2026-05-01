import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("Text Untersuchen");                                         // Programm Name
        Scanner userInput = new Scanner(System.in);                                     // Scanner Objekt, um die Eingabe einzulesen
        String myInput;
        int userChoice;
        String vowels = "aeiouäöü";
        String marks = "-_#+*/&%$§(){[]}?!><|.,:;´´``'\"\\";
        do {                                                                            // Schleife für gesamt Programm
            int consonantsCounter = 0, vowelsCounter = 0, marksCounter = 0, spaceCounter = 0;
            System.out.println("Geben Sie bitte einen Satz ein");
            myInput = userInput.nextLine().toLowerCase();                               // die Eingabe in Variable speichern
            for(char ch: myInput.toCharArray()){                                        // Die Eingabe in Array umwandeln und mit for each Schleife durchführen
                if (Character.isLetter(ch)){                                            // Überprüfen Buchstabe Fall
                    if (vowels.indexOf(ch) != -1) {                                     // Überprüfen, ob ein Vokale in diese Position
                        ++ vowelsCounter;                                               // Vokale Zähler um eins erhöhen
                    }else {                                                             // Falls keine Vokale
                        ++ consonantsCounter;                                           // Konsonant Zähler um eins erhöhen
                    }
                } else if (marks.indexOf(ch) != -1) {                                   // Überprüfen, ob ein Satzzeichen in diese Position
                    ++ marksCounter;                                                    // Satzzeichen Zähler um eins erhöhen
                } else if (Character.isWhitespace(ch)) {                                // Überprüfen, ob ein Leerzeichen in diese Position
                    ++ spaceCounter;                                                    // Leerzeichen Zähler um eins erhöhen
                }
            }
            System.out.println("Vokale: " + vowelsCounter);
            System.out.println("Konsonanten: " + consonantsCounter);                    // Ergebnis Ausgeben
            System.out.println("Satzzeichen: " + marksCounter);
            System.out.println("Leerzeichen: " + spaceCounter);
            System.out.println("Eingabelänge: " + myInput.length());
            while (true) {                                                              // Schleife für die neustart Abfrage
                System.out.println("Weiter spielen drücken Sie bitte 1\nProgramm beenden drücken Sie bitte 0\n");
                if (userInput.hasNextInt()) {                                           // Überprüfen, ob die Eingabe Integer ist
                    userChoice = userInput.nextInt();                                   // Die Eingabe in Variable speichern
                    if (userChoice == 1 || userChoice == 0) {                           // Überprüfen, ob die Eingabe ein von den richtigen Werten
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