package at.clup.operations;

import at.clup.models.Player;
import at.clup.models.Team;
import at.clup.models.Trainer;
import at.khallouf.validity.Validity;

import java.util.List;
import java.util.Scanner;

public class MyMethod {
    Scanner scanner = new Scanner(System.in);
    Validity validity = new Validity();
    public MyMethod() {
    }
    public void myMenuList(String[] items){
        for (String item : items) {
            System.out.println(item);
        }
    }
    public Object createPerson(int myValue){
        String[] myArray = {"Geben Sie bitte der Vorname ein\n",
                "Geben Sie bitte der Nachname ein\n",
                "Geben Sie bitte das Geburtsdatum ein. Form (TT.MM.JJJJ)\n",
                "Geben Sie bitte die Telefonnummer ein\n",
                "Geben Sie bitte die Adresse ein z.B (Musterstraße 11, 8010 Graz)\n",
                "Geben Sie bitte die Position des Spieler ein\n",
                "Geben Sie bitte die Qualifikation des Trainer ein\n"};
        Object object;
        String name = null,
                surname = null,
                birthday = null,
                phone = null,
                address = null,
                position,
                qualifications;
        int i = 0;
        do {
            System.out.println(myArray[i]);
            String myText = scanner.nextLine();
            if (! myText.isEmpty()){
                boolean valid = false;
                switch (i) {
                    case 0 -> {
                        valid = validity.checkName(myText);
                        if (valid) name = myText;
                    }
                    case 1 -> {
                        valid = validity.checkName(myText);
                        if (valid) surname = myText;
                    }
                    case 2 -> {
                        valid = validity.checkDate(myText);
                        if (valid) birthday = myText;
                    }
                    case 3 -> {
                        valid = validity.checkPhone(myText);
                        if (valid) phone = myText;
                    }
                    case 4 -> {
                        valid = validity.checkAddress(myText);
                        if (valid) address = myText;
                    }
                }

                if (valid) {
                    i++;
                }
            }
        }while (i <= myArray.length-3);
        if (myValue == 1) {
            while (true) {
                System.out.println(myArray[5]);
                String pos = scanner.nextLine();
                if (validity.checkName(pos)) {
                    position = pos;
                    object = new Player(name, surname, birthday, phone, address, position);
                    break;
                }
            }
        } else {
            while (true) {
                System.out.println(myArray[6]);
                String qual = scanner.nextLine();
                if (validity.checkName(qual)) {
                    qualifications = qual;
                    object = new Trainer(name, surname, birthday, phone, address, qualifications);
                    break;
                }
            }
        }
        return object;
    }
    public int intChoice(String myInput){
        int inputInt;
        while (true) {
            System.out.println(myInput +"\n");
            String userInput = scanner.nextLine();
            if (validity.checkInt(userInput)) {
                inputInt = Integer.parseInt(userInput);
                break;
            }else {
                System.out.println("Bitte nur ganze Zahl eingeben\n");
            }
        }
        return inputInt;
    }
    public Team itemsView(List<Team> myTeams, String myText){
        Team team = null;
        if (!myTeams.isEmpty()) {
            for (int i = 0; i < myTeams.size(); i++) {
                System.out.println((i + 1) + "___" + myTeams.get(i).getName());
            }
            int myValue = intChoice(myText + "\n");
            if (myValue >= 1 && myValue <= myTeams.size()) {
                team = myTeams.get(myValue - 1);
            } else {
                System.out.println("Ungültige Auswahl.\n");
            }
        } else {
            System.out.println("Keine Mannschaften gefunden\n");
        }
        return team;
    }
    public <T> void showItems(List<T> items){
        for (int i = 0; i < items.size(); i++){
            System.out.println((i + 1) + "___" + items.get(i));
        }
    }
}
