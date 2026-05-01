import java.util.Scanner;

public class Main {
    static double mySum(double... myArray){                                 // Eine Methode, um die Summe zu berechnen
        double sum = 0;                                                     // Variablen, um die Zahlen in Array zu vergleichen
        for (double number: myArray) {                                      // Eine Schleife, um Array Elemente durchzuführen
            sum += number;
        }
        return sum;                                                         // Die Summe zurückgeben
    }
    public static void main(String[] args) {
        System.out.println("Summe beliebige Zahlen");                       // Programm Name
        Scanner userInput = new Scanner(System.in);                         // Scanner Objekt, um die Eingabe einzulesen
        int userChoice;
        double volume;
        do {                                                                // Schleife für gesamt Programm
            while (true){
                System.out.println("Geben Sie Umsatzzahlen Anzahl bitte ein\n");
                if (userInput.hasNextInt()) {                               // Überprüfen, ob die Eingabe Integer ist
                    userChoice = userInput.nextInt();                       // Die Eingabe in Variable speichern
                    userInput.nextLine();
                    if (userChoice > 1) {                                   // Überprüfen, ob die Eingabe ein von den richtigen Werten
                        break;
                    }else {
                        System.out.println("Geben Sie bitte eine Zahl ein, die größer als 1 ist\n");
                    }
                }else{                                                      // Fehlermeldung bei falsche Eingabe
                    System.out.println("Geben Sie bitte eine ganze Zahl ein\n");
                    userInput.next();                                       // Buffer entleeren
                }
            }
            double [] numbers = new double[userChoice];                     // Array, um die Zahlen zu speichern
            int i = 0;
            while ( i < userChoice ) {                                      // Schleife, um die umsatz Zahlen zu speichern
                System.out.println("Geben Sie bitte Umsatz " + (i + 1) + " ein z.B. (55,00)\n");
                if (userInput.hasNextDouble()){
                    volume = userInput.nextDouble();
                    numbers[i] = volume;                                    // Die eingegebene Zahl in Array speichern
                    i ++;
                }else {
                    System.out.println("Geben Sie bitte eine gültige Zahl ein\n");
                    userInput.next();
                }
            }
            double sum = mySum(numbers);
            System.out.printf("Die Summe von die %d eingegebene Umsätze ist %.2f\n",userChoice,sum);
            while (true) {                                                  // Schleife für die neustart Abfrage
                System.out.println("Weiter vergleichen drücken Sie bitte 1\nProgramm beenden drücken Sie bitte 0\n");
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