package at.fuhrpark.operations;

import at.khallouf.validity.Validity;

import java.util.List;
import java.util.Scanner;

public class ParkManager {
    Scanner scanner = new Scanner(System.in);
    Validity validity = new Validity();
    public ParkManager(){}
    public void myMenuList(String[] items){
        for (String item : items) {
            System.out.println(item + "\n");
        }
    }

    public int intChoice(String myInput, int myValue){
        int inputInt;
        while (true) {
            System.out.println(myInput +"\n");
            String userInput = scanner.nextLine();
            if (validity.checkInt(userInput)) {
                inputInt = Integer.parseInt(userInput);
                if (inputInt >0 && inputInt <= myValue) {
                    break;
                }else {
                    System.out.println("Geben Sie bitte eine Zahl zwischen 1 und 4 ein\n");
                }
            }else {
                System.out.println("Bitte nur ganze Zahl eingeben\n");
            }
        }
        return inputInt;
    }

    public <T> void showItems(List<T> items){
        for (int i = 0; i < items.size(); i++){
            System.out.println((i + 1) + "___" + items.get(i));
        }
    }
}
