import java.util.Scanner;

public class IntegerCheck {
    public int myCheck (String myString, int myInt){
        Scanner userInput = new Scanner(System.in);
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
