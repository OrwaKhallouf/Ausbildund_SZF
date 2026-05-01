import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        int userChoice;                                                 // Meine Variablen Definieren
        float firstNumber = 0, secondNumber = 0, result = 0;
        while(true){
            System.out.println("Taschenrechner\n");                     // Programm Name
            Scanner userInput = new Scanner(System.in);                 // Scanner Object, um die eingaben einzulesen
            System.out.println("Addieren drücken Sie bitte 1\n" +       // Menüwahl Liste
                    "Subtrahieren drücken Sie bitte 2\n" +
                    "Multiplizieren drücken Sie bitte 3\n" +
                    "Dividieren drücken Sie bitte 4\n" +
                    "Programm schließen drücken Sie bitte 0\n");
            if (userInput.hasNextInt()) {                               // Prüfen, ob die Eingabe Integer ist
                userChoice = userInput.nextInt();                       // Die Eingabe in Variable speichern
                if (userChoice == 0) {
                    return;
                }else{
                    System.out.println("Geben Sie die erste Zahl ein\n");  // Der Benutzer fordern die erste Zahl einzugeben
                    if (userInput.hasNextFloat()) {                        // Prüfen, ob die Eingabe Float ist
                        firstNumber = userInput.nextFloat();               // Die Eingabe in Variable speichern
                    }else{                                                 // Fehlermeldung, falls die Eingabe keine Zahl ist
                        System.out.println("Geben Sie bitte entweder eine Ganzzahl oder Gleitkommazahl in Form 0,00 ein\n");
                    }
                    System.out.println("Geben Sie die zweite Zahl ein\n"); // Der Benutzer fordern die zweite Zahl einzugeben
                    if (userInput.hasNextFloat()) {                        // Prüfen, ob die Eingabe Float ist
                        secondNumber = userInput.nextFloat();              // Die Eingabe in Variable speichern
                    }else{                                                 // Fehlermeldung, falls die Eingabe keine Zahl ist
                        System.out.println("Geben Sie bitte entweder eine Ganzzahl oder Gleitkommazahl in Form 0.00 ein\n");
                    }
                    switch (userChoice) {                                  // Die Benutzerwahl switchen
                        case 1:
                            result = firstNumber + secondNumber;           // Addieren
                            break;
                        case 2:
                            result = firstNumber - secondNumber;           // Subtrahieren
                            break;
                        case 3:
                            result = firstNumber * secondNumber;           // Multiplizieren
                            break;
                        case 4:
                            result = firstNumber / secondNumber;           // Dividieren
                            break;
                        default:
                            System.out.println("Drücken Sie bitte 1, 2, 3, oder 4\n");
                            break;
                    }                   // Ergebnis zeigen
                    System.out.printf("Ergebnis ist: %.2f\n", result);
                }
            }else {
                System.out.println("Drücken Sie bitte 0,1, 2, 3, oder 4\n");
            }
        }
    }
}