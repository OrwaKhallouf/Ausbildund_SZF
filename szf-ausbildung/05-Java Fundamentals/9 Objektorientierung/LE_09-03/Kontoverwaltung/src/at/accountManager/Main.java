package at.accountManager;

import at.accountManager.accountManagment.AccountManaging;
import at.accountManager.models.Account;
import at.accountManager.models.Customer;
import at.khallouf.validity.Validity;

import java.util.List;
import java.util.Scanner;

public class Main{
    public static void main(String[] args) {
        int userChoice = -1;
        int accountNumber;
        String userChoiceStr;
        Customer customer;
        Account account;
        double amount;
        Scanner scanner = new Scanner(System.in);
        Validity validity = new Validity();
        AccountManaging managing = new AccountManaging();
        List<Account> accounts = managing.getAccounts();
        String[] myMenu = {"-1- Konto einfügen",
                           "-2- Konto löschen",
                           "-3- Kontostand berechnen",
                           "-4- Geld abheben",
                           "-5- Geld einzahlen",
                           "-6- Ein Konto Daten zeigen",
                           "-7- Alle Konten Daten zeigen",
                           "-0- Programm beenden"};
        do {
            managing.myMenuList(myMenu);
            userChoiceStr = scanner.nextLine();
            if (validity.checkInt(userChoiceStr)){
                userChoice = Integer.parseInt(userChoiceStr);
                if (userChoice >= 0 && userChoice <= 7){
                    switch (userChoice){
                        case 1 ->{
                            customer = managing.createCustomer();
                            while (true) {
                                System.out.println("Geben Sie bitte ein sechs stellige Kontonummer ein");
                                userChoiceStr = scanner.nextLine();
                                if (userChoiceStr.length() == 6 && validity.checkInt(userChoiceStr)) {
                                    accountNumber = Integer.parseInt(userChoiceStr);
                                    break;
                                }
                            }
                            managing.createAccount(accountNumber,customer);
                        }
                        case 2 ->{
                            account = managing.accountChoice(accounts,"Drücken Sie die Konto Folgenummer, um ein Konto zu löschen");
                            accounts.remove(account);
                        }
                        case 3 ->{
                            account = managing.accountChoice(accounts,"Drücken Sie die Konto Folgenummer, um Kontostand zu berechnen");
                            amount = account.getBalance();
                            accountNumber = account.getAccountNumber();
                            System.out.printf("%d ___ Kontostand ist : %.2f €\n",accountNumber,amount);
                        }
                        case 4 -> managing.depositOrWithdraw("Drücken Sie die Konto Folgenummer, um Geld abzuheben",1);
                        case 5 -> managing.depositOrWithdraw("Drücken Sie die Konto Folgenummer, um Geld einzuzahlen",2);
                        case 6 ->{
                            account = managing.accountChoice(accounts,"Drücken Sie die Konto Folgenummer, um die Daten zu zeigen");
                            System.out.println(account);
                            System.out.println(account.getCustomer());
                        }
                        case 7 ->{
                            for (Account accountShow:accounts){
                                System.out.println(accountShow);
                                System.out.println(accountShow.getCustomer());
                            }
                        }
                    }
                }else {
                    System.out.println("Geben Sie bitte eine Zahl zwischen 0 und 7 ein\n");
                }
            }else {
                System.out.println("Geben Sie bitte nur eine ganze Zahl ein\n");
            }
        }while (userChoice != 0);
        }

    }
