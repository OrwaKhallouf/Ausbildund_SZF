import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        MyMethod method = new MyMethod();
        Scanner userInput = new Scanner(System.in);
        int userChoice ;                                                        // Meine Variablen Definieren
        String firstNumber, secondNumber;
        do {
            System.out.println("Taschenrechner\n");                             // Programm Name
            while (true) {
                System.out.println("Addieren drücken Sie bitte 1\n" +           // Menüwahl Liste
                        "Subtrahieren drücken Sie bitte 2\n" +
                        "Multiplizieren drücken Sie bitte 3\n" +
                        "Dividieren drücken Sie bitte 4\n");
                if (userInput.hasNextInt()) {                                    // Überprüfen, ob die Eingabe Integer ist
                    userChoice = userInput.nextInt();                            // Die Eingabe in Variable speichern
                    userInput.nextLine();
                    if (userChoice >=1 && userChoice <=4) {                      // Überprüfen, ob die Eingabe gültig ist
                        break;
                    }
                } else {
                    System.out.println("Ungültige Eingabe\n");                   // Fehlermeldung
                    userInput.next();                                            // Buffer entleeren
                }
            }
            while (true) {
                System.out.println("Geben Sie bitte die erste Zahl ein\n");
                firstNumber = userInput.nextLine().trim();                       // Die eingabe in Variable speichern
                if (method.intCheck(firstNumber)) {                              // Meine Methode aufrufen, um die Eingabe zu prüfen (Integer)
                    break;
                } else if (method.doubleCheck(firstNumber)) {                    // Meine Methode aufrufen, um die Eingabe zu prüfen (Double)
                    firstNumber = firstNumber.replace(",", ".");
                    break;
                } else {
                    System.out.println("Ungültige Eingabe\n");
                }
            }
            while (true) {
                System.out.println("Geben Sie bitte die zweite Zahl ein\n");
                secondNumber = userInput.nextLine().trim();
                if (method.intCheck(secondNumber)) {
                    if (userChoice == 4 && Integer.parseInt(secondNumber) == 0) { // Bei Dividieren die Eingabe darf nicht 0 sein
                        System.out.println("Division durch 0 ist nicht erlaubt!\n");
                        continue;
                    }
                    break;
                } else if (method.doubleCheck(secondNumber)) {
                    secondNumber = secondNumber.replace(",", ".");
                    break;
                }
                else {
                    System.out.println("Ungültige Eingabe\n");
                }
            }
            if (method.intCheck(firstNumber) && method.intCheck(secondNumber)) {
                System.out.printf("Ergebnis: %d\n",                               // Meine Methode aufrufen, um das Ergebnis zu berechnen (Integer)
                        method.calculate(userChoice,
                                Integer.parseInt(firstNumber),
                                Integer.parseInt(secondNumber)));
            } else {                                                              // Meine Methode aufrufen, um das Ergebnis zu berechnen (Double)
                System.out.printf("Ergebnis: %.2f\n",
                        method.calculate(userChoice,
                                Double.parseDouble(firstNumber),
                                Double.parseDouble(secondNumber)));
            }
            while (true) {                                                  // Schleife für die neustart Abfrage
                System.out.println("Weiter umrechnen drücken Sie bitte 1\nProgramm beenden drücken Sie bitte 0\n");
                if (userInput.hasNextInt()) {                               // Überprüfen, ob die Eingabe Integer ist
                    userChoice = userInput.nextInt();                       // Die Eingabe in Variable speichern
                    userInput.nextLine();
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