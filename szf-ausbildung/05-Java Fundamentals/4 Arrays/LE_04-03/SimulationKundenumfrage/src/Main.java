import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("Simulation Kund*innenumfrage");                             // Programm Name
        Scanner userInput = new Scanner(System.in);                         // Scanner Objekt, um die Eingabe einzulesen
        Random rand = new Random();                                         // Random Objekt, um Zufallszahl zu erzeugen
        int userChoice;
        do {                                                                // Schleife für gesamt Programm
            int customerNumber;
            while (true){                                                   // Schleife für die Eingabe
                System.out.println("Geben Sie bitte eine Kund*innenzahl ein, um zu simulieren");
                if (userInput.hasNextInt()) {                               // Überprüfen, ob die Eingabe einen Text ist
                    customerNumber = userInput.nextInt();                   // die Eingabe in Variable speichern
                    if (customerNumber > 1) {                               // Überprüfen, ob die Eingabe grösser als 1
                        break;
                    }else {
                        System.out.println("Geben Sie bitte eine Zahl ein, die grösser als 1 ");
                    }                                                       // Fehlermeldungen bei falscher Eingabe
                }else {
                    System.out.println("Geben Sie bitte eine ganze Zahl ein");
                    userInput.next();                                       // Buffer entleeren
                }
            }
            int [] evaluationArray = new int[customerNumber];               // Ein Array, um die erzeugte Zahlen zu speichern
            int evaluationSum =0;
            int notRecommendCounter = 0;
            int acceptableCounter = 0;                                      // Ein Zähler für jede Bewertung
            int excellentCounter = 0;
            for (int i = 0 ; i <customerNumber; i++){                       // Schleife, um der gesamter Array durchzuführen
                int evaluation = rand.nextInt(3) + 1;                // Neue Zahl erzeugen
                evaluationArray[i] = evaluation;                            // Die erzeugte Zahl in Position i speichern
                evaluationSum += evaluation;                                // Die erzeugte Zahl zu Summe addieren
                if (evaluation == 1){
                    notRecommendCounter++;
                } else if (evaluation == 2) {                               // Die erzeugte Zahlen vergleichen und die Zählerwerte setzen
                    acceptableCounter++;
                }else{
                    excellentCounter++;
                }
            }
            float average = (float) evaluationSum / customerNumber;                                       // Gesamtbewertung berechnen
            float notRecommendPercent = (float) ((notRecommendCounter * 100.0 ) / customerNumber);
            float acceptablePercent = (float) ((acceptableCounter * 100.0 ) / customerNumber);            // Prozente Berechnen
            float excellentPercent = (float) ((excellentCounter * 100.0 ) / customerNumber);
            // Ergebnis zeigen
            System.out.printf("Simulation Ergebnis für %d Kund*innen:\n" +
                              "Nicht empfehlenswert: %d Kund*innen\n Prozentual %.2f %%\n" +
                              "Akzeptabel: %d Kund*innen\n Prozentual %.2f %%\n" +
                              "Hervorragend: %d Kund*innen\n Prozentual %.2f %%\n" +
                              "Die Gesamtbewertung des Produkt: %.2f\n",
                              customerNumber,
                              notRecommendCounter,notRecommendPercent,
                              acceptableCounter,acceptablePercent,
                              excellentCounter,excellentPercent,
                              average);
            while (true) {                                                  // Schleife für die neustart Abfrage
                System.out.println("Weiter simulieren drücken Sie bitte 1\nProgramm beenden drücken Sie bitte 0\n");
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