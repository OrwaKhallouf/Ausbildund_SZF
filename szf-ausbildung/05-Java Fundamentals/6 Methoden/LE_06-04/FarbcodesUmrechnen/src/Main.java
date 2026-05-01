import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        System.out.println("Farbcodes Umrechnen");                             // Programm Name
        Validieren check = new Validieren();                                   // Ein Objekt für die Integer Validieren
        Scanner scann = new Scanner(System.in);
        int choice;
        int rValue = 0, gValue = 0, bValue = 0;
        do {
            choice = check.intCheck("RGB zu CMY drücken Sie bitte 1\nCSS zu CMY drücken Sie bitte 2\n");
            if (choice == 1) {                                                 // RGB zu CMY
                while (true) {
                    System.out.println("Geben Sie bitte RGB Farbcode ein z.B.(255,0,0)\n");
                    String[] rgbInput = scann.nextLine().split(",");    // Eingabe nach Komma aufteilen und in Array speichern
                    if (rgbInput.length == 3) {                               // Eingabe prüfen
                        rValue = Integer.parseInt(rgbInput[0].trim());        // Die Variablen zu Integer umwandeln
                        gValue = Integer.parseInt(rgbInput[1].trim());
                        bValue = Integer.parseInt(rgbInput[2].trim());
                        int[] rgb = check.grbCheck(rValue, gValue, bValue);   // Array, um die Integer Werte zu speichern
                        if(rgb != null) {
                            break;
                        }
                    } else {
                        System.out.println("Ungültige Farbcode\n");
                    }
                }
            } else if (choice == 2) {                                        // CSS zu CMY
                String cssInput = check.cssCheck();                          // Eingabe prüfen
                int[] rgb = check.cssToRgb(cssInput);                        // Array, um die Integer Werte zu speichern
                rValue = rgb[0];
                gValue = rgb[1];
                bValue = rgb[2];
            } else {
                System.out.println("Geben Sie bitte 1 oder 2 ein\n");
            }
            double[] cmyCode = check.rgbToCmy(rValue,gValue,bValue);         // zu CMY umwandeln und in Array speichern
            System.out.printf("CMY Werte : C=%.1f, M=%.1f, Y=%.1f\n",cmyCode[0],cmyCode[1],cmyCode[2]);
            while (true){
                choice = check.intCheck("Weiter vergleichen drücken Sie bitte 1\nProgramm beenden drücken Sie bitte 0\n");
                if (choice == 1 || choice == 0){
                    break;
                }else {
                    System.out.println("Geben Sie bitte 1 oder 0 ein\n");
                }
            }
        }while (choice ==1);
    }
}