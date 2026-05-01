import java.util.Random;
import java.util.Scanner;

public class Main {
    static double[] check(double[] myArray){                                // Eine Methode, um Minimum und Maximum zu finden
        double min = myArray[0];
        double max = myArray[0];                                            // Variablen, um die Zahlen in Array zu vergleichen
        for (int i = 1; i < myArray.length; i++) {                          // Eine Schleife, um Array Elemente durchzuführen
            if (myArray[i] < min) {
                min = myArray[i];
            }                                                               // Die Elemente vergleichen und in den Variablen speichern
            if (myArray[i] > max) {
                max = myArray[i];
            }
        }
        return new double[]{min, max};                                      // Das Minimum und Maximum  als Array zurückgeben
    }
    public static void main(String[] args) {
        System.out.println("Minimum und Maximum");                          // Programm Name
        Scanner userInput = new Scanner(System.in);                         // Scanner Objekt, um die Eingabe einzulesen
        Random rand = new Random();                                         // Random Objekt, um Zufallszahl zu erzeugen
        int userChoice;
        do {                                                                // Schleife für gesamt Programm
            double [] volume = new double[100];                             // Array, um die zufällige Zahlen zu speichern
            for (int i = 0; i < 100; i++) {                                 // Schleife, um die umsatz Zahlen zu erzeugen
                double number = 1000 + (9000 * rand.nextDouble());          // Eine Zahl zwischen 1000 und 10000 erzeugen
                volume[i] = number;                                         // Die erzeugte Zahl in Array speichern
            }
            for(int i = 0;i < 100;i++){                                     // Schleife, um die umsatz Zahlen durchzuführen
                System.out.printf(" Umsatz %d: %.2f €",i +1,volume[i]);     // Eine Zahl ausgeben
                if ((i +1) % 10 == 0){                                      // Alle 10 Zahlen neue Zeile einfügen
                    System.out.println();
                }
            }
            double[] result = check(volume);                                // Meine Methode aufrufen, um die Zahlen zu vergleichen
            System.out.printf("Minimum Umsatz : %.2f\nMaximum Umsatz : %.2f\n",result[0],result[1]);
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