package at.accountManager.accountManagment;

import at.accountManager.models.Account;
import at.accountManager.models.Customer;
import at.khallouf.validity.Validity;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class AccountManaging {
    private final List<Account> accounts;
    private final Scanner scanner = new Scanner(System.in);
    private final Validity validity = new Validity();


    public AccountManaging() {                                      // Konstruktor für die Klasse
        this.accounts = new ArrayList<>();
    }

    public List<Account> getAccounts() {
        return accounts;
    }

    public void myMenuList(String[] items){                         // Eine Methode, um Menülist zu erzeugen
        for (String item : items) {                                 // Alle Elemente in Array durchführen
            System.out.println(item);                               // Ein Element zeigen
        }
    }

    public int intChoice(String myInput){                           // Eine Methode, um Integer Eingabe einzulesen
        int inputInt;
        while (true) {                                              // Schleife, für die Eingabe
            System.out.println(myInput +"\n");                      // Der Benutzer anfragen
            String userInput = this.scanner.nextLine();             // die Eingabe auslesen und als String speichern
            if (validity.checkInt(userInput)) {                     // Prüfen, ob die Eingabe Integer ist durch mein Validierenklasse
                inputInt = Integer.parseInt(userInput);             // Die Eingabe zu Integer umwandeln
                break;                                              // Schleife beenden
            }else {                                                 // Fehlermeldung bei falsche eingabe
                System.out.println("Bitte nur ganze Zahl eingeben\n");
            }
        }
        return inputInt;                                            // Die Eingebe als Integer zurückgeben
    }

    public Double doubleChoice(String myInput){                     // Eine Methode, um Double Eingabe einzulesen
        double amount;
        while (true){                                               // Schleife, für die Eingabe
            System.out.println(myInput + "\n");                     // Der Benutzer anfragen
            String userChoiceStr = scanner.nextLine();              // die Eingabe auslesen und als String speichern
            if (validity.checkDouble(userChoiceStr)){               // Prüfen, ob die Eingabe Double ist durch mein Validierenklasse
                amount = Double.parseDouble(userChoiceStr);         // Die Eingabe zu Double umwandeln
                break;
            }else {                                                 // Fehlermeldung bei falsche eingabe
                System.out.println("Geben Sie bitte nur Ganzzahl oder Gleitkommazahl z.b (200 oder 200.55)\n");
            }
        }
        return amount;                                              // Die Eingebe als Double zurückgeben
    }

    public Customer createCustomer(){                               // Eine Methode, um neue Kunden einzufügen
        String[] myArray = {"Geben Sie bitte der Vorname ein",
                "Geben Sie bitte der Nachname ein",
                "Geben Sie bitte das Geburtsdatum ein. Form (TT.MM.JJJJ)",
                "Geben Sie bitte die Telefonnummer ein",
                "Geben Sie bitte die Adresse ein z.B (Musterstraße 11, 8010 Graz)"};
        String name = null,                                         // Variablen, um die daten zu speichern
                surname = null,
                birthday = null,
                phone = null,
                address = null;
        int i = 0;                                                  // Eine Variable, um zwischen die Eingaben zu wechseln
        do {                                                        // Schleife, um die Eingabe zu wiederholen, bei falsche Eingabe
            System.out.println(myArray[i]);                         // Benutzer Anfrage
            String myText = this.scanner.nextLine();                // die Eingabe auslesen und als String speichern
            if (! myText.isEmpty()){                                // prüfen, dass die Eingabe nicht leer ist
                boolean valid = false;                              // Boolean Variable, um die Eingabe zu Validieren
                switch (i) {
                    case 0 -> {                                     // Vorname Validieren und speichern
                        valid = validity.checkName(myText);
                        if (valid) name = myText;
                    }
                    case 1 -> {                                     // Nachname Validieren und speichern
                        valid = validity.checkName(myText);
                        if (valid) surname = myText;
                    }
                    case 2 -> {                                     // Geburtsdatum Validieren und speichern
                        valid = validity.checkDate(myText);
                        if (valid) birthday = myText;
                    }
                    case 3 -> {                                     // Telefon Validieren und speichern
                        valid = validity.checkPhone(myText);
                        if (valid) phone = myText;
                    }
                    case 4 -> {                                     // Adresse Validieren und speichern
                        valid = validity.checkAddress(myText);
                        if (valid) address = myText;
                    }
                }
                if (valid) {                                        // jede gültige Eingabe meine Variable um eins erhöhen
                    i++;
                }
            }
        }while (i < myArray.length);
        return new Customer(name,surname,birthday,phone,address);
    }
    public void createAccount(int accountNumber, Customer customer){
        for (Account acc : accounts) {
            if (acc.getAccountNumber() == accountNumber) {
                System.out.println("Ein Konto mit dieser Nummer existiert bereits!");
                return;
            }
        }
        Account account = new Account(accountNumber, customer);
        accounts.add(account);
    }

    public Account accountChoice(List<Account> myAccounts, String myText){
        Account account = null;
        if (!myAccounts.isEmpty()) {
            for (int i = 0; i < myAccounts.size(); i++) {
                System.out.println("Folgenummer " + (i + 1) + "___" + myAccounts.get(i));
            }
            int myValue = intChoice(myText + "\n");
            if (myValue >= 1 && myValue <= myAccounts.size()) {
                account = myAccounts.get(myValue - 1);
            } else {
                System.out.println("Ungültige Auswahl.\n");
            }
        } else {
            System.out.println("Keine Konten gefunden\n");
        }
        return account;
    }
    public void depositOrWithdraw(String myInput, int myValue){
        Account account = accountChoice(accounts,myInput);
        double amount = doubleChoice("Geben Sie bitte den Betrag ein");
        if (myValue == 1){
            account.deposit(amount);
        }else {
            account.withdraw(amount);
        }
        System.out.println(account);
    }
}
