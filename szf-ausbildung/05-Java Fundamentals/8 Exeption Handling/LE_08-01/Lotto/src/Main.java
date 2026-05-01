import java.util.Arrays;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("Lotto");                                 // Programm Name
        Scanner userInput = new Scanner(System.in);
        Check check = new Check();
        int choice = 0;
        do {                                                         // Schleife für gesamt Programm
            int[] lotto = check.lottoNumbers();
            System.out.println("Das sind Ihre Lottozahlen: " + Arrays.toString(lotto));
            while (true){
                System.out.println("Weiter spielen drücken Sie bitte 1\nProgramm beenden drücken Sie bitte 0\n");
                if (userInput.hasNextInt()) {                         // Überprüfen, ob die Eingabe Integer ist
                    choice = userInput.nextInt();                     // Die Eingabe in Variable speichern
                }
                if (choice == 1 || choice == 0){
                    break;
                }else {
                    System.out.println("Geben Sie bitte 1 oder 0 ein\n");
                }
            }
        }while (choice == 1);
    }
}