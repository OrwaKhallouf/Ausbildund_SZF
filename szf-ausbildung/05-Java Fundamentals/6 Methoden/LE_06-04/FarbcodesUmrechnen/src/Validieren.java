import java.util.Scanner;

public class Validieren {
    Scanner userInput = new Scanner(System.in);
    public int intCheck(String myString){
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
    public int[] grbCheck(int r, int g, int b) {
        if (r >= 0 && r <= 255 && g >= 0 && g <= 255 && b >= 0 && b <= 255){
            return new int[]{r,g,b};
        }
        return null;
    }
    public String cssCheck() {
        String myInput;
        while (true) {                                                   // Schleife für die Eingabe
            System.out.println("Geben Sie bitte eine Farbencode ein z.b.(#FFAA00)\n");
            if (userInput.hasNext()) {                                  // Überprüfen, ob die Eingabe einen Text ist
                String colorCode = userInput.nextLine().toUpperCase();  // die Eingabe in Variable speichern
                if ((colorCode.startsWith("#")) && (colorCode.length() == 7 || colorCode.length() == 4)) {  // Überprüfen, ob die Länge passt
                    myInput = colorCode;
                    break;
                } else {
                    System.out.println("Ungültiger Farbencode");        // Fehlermeldungen bei falscher Eingabe
                }
            } else {
                System.out.println("Ungültiger Farbencode");
                userInput.next();                                       // Buffer entleeren
            }
        }
        return myInput;
    }
    public int[] cssToRgb(String myCode){
        myCode = myCode.substring(1);
        int red;
        int green;
        int blue;
        if (myCode.length() == 3) {
            myCode = "" + myCode.charAt(0) + myCode.charAt(0)               // Zeichen verdoppeln
                    + myCode.charAt(1) + myCode.charAt(1)
                    + myCode.charAt(2) + myCode.charAt(2);
        }                                                                   //jeder code Teil auf Decimal umwandeln
        red = Integer.parseInt(myCode.substring(0, 2), 16);
        green = Integer.parseInt(myCode.substring(2, 4), 16);
        blue = Integer.parseInt(myCode.substring(4, 6), 16);
        return new int[]{red,green,blue};
    }
    public double[] rgbToCmy(int r, int g, int b){
        double c = (255 -r) / 255.0 * 100;
        double m = (255 -g) / 255.0 * 100;
        double y = (255 -b) / 255.0 * 100;
        return new double[]{c,m,y};
    }
}
