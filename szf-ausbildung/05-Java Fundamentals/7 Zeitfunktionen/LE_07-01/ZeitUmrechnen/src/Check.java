import java.time.YearMonth;
import java.util.Scanner;

public class Check {
    public boolean isValidTime(String input) {
        if (!input.matches("\\d{2}:\\d{2}")) {                   //prüfen ob Format stimmt (HH:mm)
            return false;
        }
        String[] parts = input.split(":");                      // die Eingabe nach (:) aufteilen
        int hours = Integer.parseInt(parts[0]);                       // Stunden und Minuten in Variablen speichern
        int minutes = Integer.parseInt(parts[1]);
        return (hours >= 0 && hours <= 23) && (minutes >= 0 && minutes <= 59);
    }
    public boolean isValidDate(String input) {
        if (!input.matches("\\d{2}\\.\\d{2}\\.\\d{4}")) {       //prüfen ob Format stimmt
            return false;
        }
        String[] parts = input.split("\\.");                    // die Eingabe nach (.) aufteilen
        int day = Integer.parseInt(parts[0]);
        int month = Integer.parseInt(parts[1]);
        int year = Integer.parseInt(parts[2]);
        if (month < 1 || month > 12) return false;
        YearMonth ym = YearMonth.of(year, month);                     // überprüfen, ob Tag/Monat/Jahr gültig ist
        int maxDays = ym.lengthOfMonth();
        return day >= 1 && day <= maxDays;
    }
    public int intCheck (String myString){
        Scanner userInput = new Scanner(System.in);
        int myInt;
        while (true){
            System.out.printf("%s\n",myString);
            if (userInput.hasNextInt()) {                               // Überprüfen, ob die Eingabe Integer ist
                myInt = userInput.nextInt();                            // Die Eingabe in Variable speichern
                break;
            }else{                                                      // Fehlermeldung bei falsche Eingabe
                System.out.println("Geben Sie bitte eine ganze Zahl ein\n");
                userInput.next();                                       // Buffer entleeren
            }
        }
        return myInt;
    }
}
