import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("IP-Adressen Umwandeln");                        // Programm Name
        Scanner userInput = new Scanner(System.in);                         // Scanner Objekt, um die Eingabe einzulesen
        int userChoice;
        do {                                                                // Schleife für gesamt Programm
            String ipAddress;
            String [] ip;
            while (true){                                                   // Schleife für die Eingabe
                System.out.println("Geben Sie bitte eine IP-Adresse ein z.b.(192.168.0.1)");
                if (userInput.hasNext()) {                                  // Überprüfen, ob die Eingabe einen Text ist
                    ipAddress = userInput.nextLine().trim();                // die Eingabe in Variable speichern
                    if (ipAddress.length() >= 7 && ipAddress.length() <= 15) {    // Überprüfen, ob die Länge passt
                        if (ipAddress.split("\\.").length == 4) {     // Überprüfen, ob die Eingabe 3 Punkte hat
                            ip = ipAddress.split("\\.");              // Die geteilte Eingabe in Array speichern
                            break;
                        }else {
                            System.out.println("Ungültiger IP-Adresse");
                        }
                    }else{
                        System.out.println("Ungültiger IP-Adresse");        // Fehlermeldungen bei falscher Eingabe
                    }
                }else {
                    System.out.println("Ungültiger IP-Adresse");
                    userInput.next();                                       // Buffer entleeren
                }
            }
            String [] ipHexStr = new String[4];                             // Array, um die umwandelten werte zu speichern
            for (int i = 0; i <= 3 ; i++){                                  // Schleife, um die Elemente der Array durchzuführen
                int ipInteger = Integer.parseInt(ip[i]);                    // String Wert zu Integer Umwandeln
                    String ipHex = Integer.toHexString(ipInteger);          // Integer Wert zu Hexadezimal umwandeln
                    ipHexStr[i] = ipHex.toUpperCase();                      // Wert in Array speichern
            }                                                    // Das Ergebnis zeigen
            System.out.printf("IP-Adresse Dezimal : %s\nIP-Adresse Hexadezimal: %s:%s:%s:%s\n",
                              ipAddress,
                              ipHexStr[0],
                              ipHexStr[1],
                              ipHexStr[2],
                              ipHexStr[3]);
            while (true) {                                                  // Schleife für die neustart Abfrage
                System.out.println("Weiter Umwandeln drücken Sie bitte 1\nProgramm beenden drücken Sie bitte 0\n");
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