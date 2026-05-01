import java.util.Arrays;
import java.util.Random;

public class Main {
    static boolean chekConsequence(int[] myArray, int...myConsequence){        // Eine Methode, um die Folge zu prüfen
        for (int i = 0;i <= myArray.length - myConsequence.length; i++) {      // Eine Schleife, um Array Elemente durchzuführen
            boolean mach = true;                                               // bei jedem neuen Startpunkt zurücksetzen
            for (int j = 0; j < myConsequence.length; j++){                    // Eine Schleife, um zweite Array Elemente durchzuführen
                if (myArray[i + j] != myConsequence[j]){
                    mach = false;
                    break;
                }
            }
            if (mach) {
                return true;                                                   // gesamte Sequenz gefunden
            }
        }
        return false;
    }
    public static void main(String[] args) {
        System.out.println("Nummern Folge Finden");                             // Programm Name
        IntegerCheck check = new IntegerCheck();                                // Ein Objekt für die Integer Validieren
        Random rand = new Random();                                             // Random Objekt für Zufall Zahlen
        int userChoice = 0;
        int choice;
        do {                                                                    // Schleife für gesamt Programm
            int [] randomArray = new int[100];
            for (int i = 0; i < 100; i++){
                randomArray[i] = rand.nextInt(10);
            }
            System.out.println("Zufallszahlen" + Arrays.toString(randomArray)); // Random Array ausgeben
            while (true){
                choice = check.myCheck("Geben Sie bitte eine Folgelänge ein",userChoice);
                if (choice > 1){                                                // Validieren Methode aufrufen und die gültigkeit prüfen
                    break;
                }else {
                    System.out.println("Geben Sie bitte eine Zahl ein, die größer als 1 ist\n");
                }
            }
            int[] consequence = new int[choice];                                // Array, um die Zahlen zu speichern
            for (int i = 0; i < choice; i++){                                   // Validieren Methode aufrufen und die gültigkeit prüfen
                consequence[i] = check.myCheck("Geben Sie bitte eine Zahl ein\n",userChoice);
            }
            boolean found = chekConsequence(randomArray,consequence);           // meine Methode aufrufen, um sequenz zu prüfen
            if (found){                                                         // Ergebnis ausgeben
                System.out.printf("Sequenz %s wurde gefunden\n",Arrays.toString(consequence));
            }else {
                System.out.printf("Sequenz %s wurde nicht gefunden\n",Arrays.toString(consequence));
            }
            while (true){
                choice = check.myCheck("Weiter vergleichen drücken Sie bitte 1\nProgramm beenden drücken Sie bitte 0",userChoice);
                if (choice == 1 || choice == 0){
                    break;
                }else {
                    System.out.println("Geben Sie bitte 1 oder 0 ein\n");
                }
            }
        }while (choice == 1);
    }
}