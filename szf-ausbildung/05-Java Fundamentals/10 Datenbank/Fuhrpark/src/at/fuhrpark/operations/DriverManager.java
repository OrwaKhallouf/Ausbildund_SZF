package at.fuhrpark.operations;

import at.fuhrpark.models.employee.Driver;
import at.khallouf.validity.Validity;

import java.util.Scanner;

public class DriverManager {
    Scanner scanner = new Scanner(System.in);
    Validity validity = new Validity();

    public DriverManager() {
    }

    public Driver createDriver(){

        String[] myEmployeeArray = {"Geben Sie bitte der Vorname ein\n",
                "Geben Sie bitte der Nachname ein\n",
                "Geben Sie bitte das Geburtsdatum ein. Form (TT.MM.JJJJ)\n",
                "Geben Sie bitte die Telefonnummer ein\n",
                "Geben Sie bitte die Adresse ein z.B (Musterstraße 11, 8010 Graz)\n",};
        String name = null,
                surname = null,
                birthday = null,
                phone = null,
                address = null;
        int i = 0;
        do {
            System.out.println(myEmployeeArray[i]);
            String myText = scanner.nextLine();
            if (!myText.isEmpty()) {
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
        }while (i < myEmployeeArray.length);
        return new Driver(name, surname, birthday, phone, address);
    }
}
