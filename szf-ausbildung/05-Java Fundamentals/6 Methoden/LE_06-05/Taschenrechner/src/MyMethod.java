import java.util.Scanner;

public class MyMethod {
    public boolean intCheck(String myString){
        return myString.matches("\\d+");
    }
    public boolean doubleCheck(String myString){
        return myString.matches("\\d+(\\.\\d+)?");
    }
    public int calculate(int myInput, int myFirst, int mySecond){
        return switch (myInput) {                   // Die Benutzerwahl switchen
            case 1 -> myFirst + mySecond;           // Addieren
            case 2 -> myFirst - mySecond;           // Subtrahieren
            case 3 -> myFirst * mySecond;           // Multiplizieren
            case 4 -> myFirst / mySecond;           // Dividieren
            default -> 0;
        };
    }
    public double calculate(int myInput, double myFirst, double mySecond){
        return switch (myInput) {                   // Die Benutzerwahl switchen
            case 1 -> myFirst + mySecond;           // Addieren
            case 2 -> myFirst - mySecond;           // Subtrahieren
            case 3 -> myFirst * mySecond;           // Multiplizieren
            case 4 -> myFirst / mySecond;           // Dividieren
            default -> 0;
        };
    }
}
