import java.util.HashSet;
import java.util.Random;
import java.util.Scanner;
import java.util.Set;

public class Main {
    public static void main(String[] args) {
        System.out.println("Lotto-Zahlensimulation");                       // Programm Name
        Scanner userInput = new Scanner(System.in);                         // Scanner Objekt, um die Eingabe einzulesen
        Random rand = new Random();                                         // Random Objekt, um Zufallszahl zu erzeugen
        int userChoice;
        do {                                                                // Schleife für gesamt Programm
            int drawNumber;
            while (true){                                                   // Schleife für die Eingabe
                System.out.println("Geben Sie bitte eine Lottozahl ein, um zu simulieren");
                if (userInput.hasNextInt()) {                               // Überprüfen, ob die Eingabe einen Text ist
                    drawNumber = userInput.nextInt();                       // die Eingabe in Variable speichern
                    if (drawNumber > 1) {                                   // Überprüfen, ob die Eingabe grösser als 1
                        break;
                    }else {
                        System.out.println("Geben Sie bitte eine Zahl ein, die grösser als 1 ");
                    }                                                       // Fehlermeldungen bei falscher Eingabe
                }else {
                    System.out.println("Geben Sie bitte eine ganze Zahl ein");
                    userInput.next();                                       // Buffer entleeren
                }
            }
            int [] frequency = new int[46];                                 // Array, um die Häufigkeit jeder Zahl zu zählen
            for (int i = 1; i <= drawNumber; i++) {                         // Schleife, um die Ziehungen Zahlen zu erzeugen
                Set<Integer> draw = new HashSet<>();                        // Arraylist, um die Zahlen zu speichern (Set und HashSet, um Duplikat zu vermeiden)
                while (draw.size() < 6) {                                   // Schleife, um Zahlen erzeugen für jede Ziehung
                    int lottoRandom = rand.nextInt(45) + 1;          // Eine Zufallszahl zwischen 1 und 45 erzeugen
                    draw.add(lottoRandom);                                  // Die erzeugte Zahl in Arraylist speichern
                }
                for (int lottoRandom : draw){                               // Schleife, um die Häufigkeit jede Zahl in der Ziehung zu zählen
                    frequency[lottoRandom]++;                               // Die Häufigkeit für die Zahl um 1 erhöhen
                }
            }
            for (int i = 1; i <= 45; i++){                                  // Schleife, um das Ergebnis zu zeigen
                double percent = (frequency[i] * 100.0) / (drawNumber * 6); // Prozent berechnen
                System.out.printf("\"Zahl %d: Häufigkeit = %d | Möglichkeit = %.2f%%\n",i,frequency[i],percent);
            }

            while (true) {                                                  // Schleife für die neustart Abfrage
                System.out.println("Weiter Überprüfen drücken Sie bitte 1\nProgramm beenden drücken Sie bitte 0\n");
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