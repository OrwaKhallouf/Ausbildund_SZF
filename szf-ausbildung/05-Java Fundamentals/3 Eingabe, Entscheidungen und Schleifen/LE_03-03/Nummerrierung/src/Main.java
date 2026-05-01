import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("Nummerierung Liste");                                       // Programm Name
        Scanner userInput = new Scanner(System.in);                                     // Scanner Objekt, um die Eingabe einzulesen
        int startInput , endInput, userChoice;
        do {                                                                            // Schleife für gesamt Programm
            while (true) {                                                              // Schleife für die erste Eingabe
                System.out.println("Geben Sie bitte eine Startzahl ein");
                if (userInput.hasNextInt()) {                                           // Überprüfen, ob die Eingabe ganze Zahl ist
                    startInput = userInput.nextInt();                                   // die Eingabe in Variable speichern
                    break;
                } else {                                                                // Fehler Meldungen, wenn die Eingabe ungültig ist
                    System.out.println("Geben Sie bitte eine ganze Zahl ein");
                    userInput.next();
                }
            }
            while (true) {                                                              // Schleife für die zweite Eingabe
                System.out.println("Geben Sie bitte eine Endzahl ein");
                if (userInput.hasNextInt()) {                                           // Überprüfen, ob die Eingabe ganze Zahl ist
                    endInput = userInput.nextInt();                                     // die Eingabe in Variable speicher
                    if (endInput > startInput) {
                        break;
                    }else{
                        System.out.println("Die Endzahl muss Größer als Startzahl sein");
                    }
                } else {                                                                // Fehler Meldungen, wenn die Eingabe ungültig ist
                    System.out.println("Geben Sie bitte eine ganze Zahl ein");
                    userInput.next();
                }
            }
            while (true) {                                                              // Schleife für die dritte Eingabe
                System.out.println("Geben Sie bitte eine Abstandzahl ein");
                if (userInput.hasNextInt()) {                                           // Überprüfen, ob die Eingabe ganze Zahl ist
                    userChoice = userInput.nextInt();                                   // die Eingabe in Variable speichern
                    if(userChoice > 0) {
                        break;
                    }else{
                        System.out.println("Die Abstandzahl muss Größer als Null sein");
                    }
                } else {                                                                // Fehler Meldungen, wenn die Eingabe ungültig ist
                    System.out.println("Geben Sie bitte eine ganze Zahl ein");
                    userInput.next();
                }
            }
            for(int i = startInput; i <= endInput; i = i+userChoice){
                System.out.printf("%d \n",i);
            }
            while (true) {
                System.out.println("Weiter spielen drücken Sie bitte 1\nProgramm beenden drücken Sie bitte 0\n");
                if (userInput.hasNextInt()) {
                    userChoice = userInput.nextInt();
                    if (userChoice == 1 || userChoice == 0) {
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