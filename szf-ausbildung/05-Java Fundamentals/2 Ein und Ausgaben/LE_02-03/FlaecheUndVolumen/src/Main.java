import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        int userChoice;
        double firstInput , secondInput , thirdInput , area, size;
        while (true){                                                               // While Schleife, um das gesamte Programm zu wiederholen
            System.out.println("Fläche und Volumen berechnen");                     // Programm Name
            Scanner userInput = new Scanner(System.in);                             // Scanner Object, um die eingaben einzulesen
            System.out.println("""
                    Rechteck Fläche und Quader Volumen drücken Sie bitte 1
                    Gleichseitiges Dreieck Fläche und Gleichseitiges Prisma Volumen  drücken Sie bitte 2
                    Kreis Fläche und Zylinder Volumen drücken Sie bitte 3
                    Programm schließen drücken Sie bitte 0
                    """);
            if(userInput.hasNextInt()){                                             // Prüfen, ob die Eingabe Integer ist
                userChoice = userInput.nextInt();                                   // Die Eingabe in Variable speichern
            }else {
                System.out.println("Geben Sie bitte 0, 1, 2 oder 3 ein");           // Fehlermeldung bei falsche Eingabe
                continue;                                                           // Das gesamte Programm Schleife wiederholen
            }
            switch (userChoice) {                                                   // Die Eingabe switchen
                case 0 -> {
                    return;                                                         // Programm schließen
                }
                case 1 -> {
                    while (true) {                                                  // While Schleife, um das erste case zu wiederholen
                        System.out.println("Geben Sie bitte die Länge in Zentimeter ein");
                        if (userInput.hasNextDouble()) {                             // Prüfen, ob die Eingabe Double ist
                            firstInput = userInput.nextDouble();                     // Die Eingabe in Variable speichern
                        } else {                                                     // Fehlermeldung bei falsche Eingabe
                            System.out.println("Geben Sie bitte eine gültige Zahl ein z.b. (11 oder 1,25)");
                            userInput.next();                                        // Falsche Eingabe entfernen
                            continue;                                                // Das erste case Schleife wiederholen
                        }
                        System.out.println("Geben Sie bitte die Breite in Zentimeter ein ");
                        if (userInput.hasNextDouble()) {                              // Prüfen, ob die Eingabe Double ist
                            secondInput = userInput.nextDouble();                     // Die Eingabe in Variable speichern
                        } else {                                                      // Fehlermeldung bei falsche Eingabe
                            System.out.println("Geben Sie bitte eine gültige Zahl ein z.b. (11 oder 1,25)");
                            userInput.next();                                         // Falsche Eingabe entfernen
                            continue ;                                                // Das erste case Schleife wiederholen
                        }
                        System.out.println("Geben Sie bitte die Höhe in Zentimeter ein");
                        if (userInput.hasNextDouble()) {                             // Prüfen, ob die Eingabe Double ist
                            thirdInput = userInput.nextDouble();                     // Die Eingabe in Variable speichern
                        } else {                                                     // Fehlermeldung bei falsche Eingabe
                            System.out.println("Geben Sie bitte eine gültige Zahl ein z.b. (11 oder 1,25)");
                            userInput.next();                                        // Falsche Eingabe entfernen
                            continue ;                                               // Das erste case Schleife wiederholen
                        }
                        area = firstInput * secondInput;                             // Rechteck Fläche berechnen
                        size = area * thirdInput;                                    // Quader Volumen berechnen
                        System.out.printf("Fläche ist: %.2f cm²\nVolumen ist: %.2f cm³\n", area, size);
                        break;                                                       // Das erste case Schleife beenden
                    }
                }
                case 2, 3 -> {
                    while (true) {                                               // While Schleife, um die zweite oder dritte case zu wiederholen
                        System.out.println("Geben Sie bitte die Seitenlänge oder Radius in Zentimeter ein ");
                        if (userInput.hasNextDouble()) {                         // Prüfen, ob die Eingabe Double ist
                            firstInput = userInput.nextDouble();                 // Die Eingabe in Variable speichern
                        } else {                                                 // Fehlermeldung bei falsche Eingabe
                            System.out.println("Geben Sie bitte eine gültige Zahl ein z.b. (11 oder 1,25)");
                            userInput.next();                                    // Falsche Eingabe entfernen
                            continue ;                                           // Das zweite oder dritte case Schleife wiederholen
                        }
                        System.out.println("Geben Sie bitte die Höhe in Zentimeter ein");
                        if (userInput.hasNextDouble()) {                         // Prüfen, ob die Eingabe Double ist
                            secondInput = userInput.nextDouble();                // Die Eingabe in Variable speichern
                        } else {                                                 // Fehlermeldung bei falsche Eingabe
                            System.out.println("Geben Sie bitte eine gültige Zahl ein z.b. (11 oder 1,25)");
                            userInput.next();                                    // Falsche Eingabe entfernen
                            continue ;                                           // Das zweite oder dritte case Schleife wiederholen
                        }
                        if (userChoice == 2) {                                   // Gleichseitiges Dreieck Fläche
                            area = (Math.pow(firstInput, 2) * Math.sqrt(3)) / 4; // Gleichseitiges Dreieck Fläche berechnen
                        } else {                                                 // Kreis Fläche
                            area = Math.PI * Math.pow(firstInput, 2);            // Kreis Fläche berechnen
                        }
                        size = area * secondInput;                               // Gleichseitiges Prisma oder Zylinder Volumen berechnen
                        System.out.printf("Fläche ist: %.2f cm²\nVolumen ist: %.2f cm³\n", area, size);
                        break;                                                   // Zweite oder Dritte case Schleife beenden
                    }
                }
                default -> System.out.println("Geben Sie bitte 0, 1, 2 oder 3 ein");      // Fehlermeldung bei falsche Eingabe
            }
        }
    }
}
