package at.accountManager.models;

public class Account {
    private int accountNumber;
    private Customer customer;
    private double balance;

    public Account(int accountNumber, Customer customer) {                          // Konstruktor für die Klasse
        this.accountNumber = accountNumber;
        this.customer = customer;
        this.balance = 0.0;
    }

    public int getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(int accountNumber) {
        this.accountNumber = accountNumber;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public void deposit(double amount){
        if (amount > 0){
            balance += amount;
        }
    }

    public void withdraw(double amount){
        if (amount > 0 && amount <= balance){
            balance -= amount;
        }else {
            System.out.println("Beitrag darf nicht kleiner als 1 und nicht größer als Kontostand\n");
        }
    }

    @Override
    public String toString() {
        return "Kontonummer : " + accountNumber +
                "  |  " + "Kunden : " + customer.getName() + " " + customer.getSurname() +
                "  |  " + "Kontostand : " + balance + "\n";
    }
}
