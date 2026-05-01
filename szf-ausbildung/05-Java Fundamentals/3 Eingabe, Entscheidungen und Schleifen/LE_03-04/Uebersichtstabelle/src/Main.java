import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("Nummerierung Liste");                                       // Programm Name
        Scanner userInput = new Scanner(System.in);                                     // Scanner Objekt, um die Eingabe einzulesen
        double lowerInput , upperInput, step, price;
        int userChoice;
        do {                                                                            // Schleife für gesamt Programm
            while (true) {                                                              // Schleife für die erste Eingabe
                System.out.println("Geben Sie bitte ein unteres Limit ein");
                if (userInput.hasNextDouble()) {                                        // Überprüfen, ob die Eingabe eine Zahl ist
                    lowerInput = userInput.nextDouble();                                // die Eingabe in Variable speichern
                    break;
                } else {                                                                // Fehler Meldungen, wenn die Eingabe ungültig ist
                    System.out.println("Geben Sie bitte eine Zahl ein");
                    userInput.next();
                }
            }
            while (true) {                                                              // Schleife für die zweite Eingabe
                System.out.println("Geben Sie bitte ein oberes Limit ein");
                if (userInput.hasNextDouble()) {                                        // Überprüfen, ob die Eingabe eine Zahl ist
                    upperInput = userInput.nextDouble();                                // die Eingabe in Variable speichern
                    if (upperInput > lowerInput) {
                        break;
                    }else{
                        System.out.println("Die oberes Limit muss Größer als unteres Limit sein");
                    }
                } else {                                                                // Fehler Meldungen, wenn die Eingabe ungültig ist
                    System.out.println("Geben Sie bitte eine Zahl ein");
                    userInput.next();
                }
            }
            step = (upperInput - lowerInput) / 10;                                      // Schrittweite berechnen
            int[] quantity = {1,10,20,30,40,50,60,70,80,90,100};                        // Eine liste für Stückzahl
            for(int i = 0; i <= 10; i++) {                                              // for Schleife, um die preise durchzuführen
                for (int j : quantity) {                                                // for each Schleife, um die Stückzahl durchzuführen
                    price = lowerInput + (i * step);
                    System.out.printf("| %d Stück %.2f | ", j, price*j);
                    if (j  == 100){
                        System.out.println();
                    }
                }
            }
            while (true) {                                                              // Schleife, um Programm zu wiederholen
                System.out.println("Weiter spielen drücken Sie bitte 1\nProgramm beenden drücken Sie bitte 0\n");
                if (userInput.hasNextInt()) {                                           // Überprüfen, ob die Eingabe eine Zahl ist
                    userChoice = userInput.nextInt();                                   // die Eingabe in Variable speichern
                    if (userChoice == 1 || userChoice == 0) {
                        break;
                    }
                }else{
                    System.out.println("Geben Sie bitte 1 oder 0 ein");
                    userInput.next();
                }
            }
        }while (userChoice == 1);                                                       // Bedienung für gesamtes Programm Schleife
    }
}