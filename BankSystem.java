// Class to manage bank account
class BankAccount {

    String name;
    int accountNumber;
    double balance;

    // Method to deposit money
    void deposit(double amount) {
        balance += amount;
    }

    // Method to withdraw money
    void withdraw(double amount) {
        if (balance >= amount) {
            balance -= amount;
        } else {
            System.out.println("Insufficient balance");
        }
    }

    // Method to transfer money to another account
    void transfer(BankAccount receiver, double amount) {
        if (balance >= amount) {
            balance -= amount;
            receiver.balance += amount;
        } else {
            System.out.println("Transfer failed due to low balance");
        }
    }

    // Method to display account details
    void display() {
        System.out.println("Name: " + name +
                " | Account No: " + accountNumber +
                " | Balance: " + balance);
    }
}

// Main class
public class BankSystem {

    public static void main(String[] args) {

        // Create bank accounts
        BankAccount a1 = new BankAccount();
        BankAccount a2 = new BankAccount();
        BankAccount a3 = new BankAccount();

        // Assign details
        a1.name = "Ali"; a1.accountNumber = 101; a1.balance = 5000;
        a2.name = "Ahmed"; a2.accountNumber = 102; a2.balance = 3000;
        a3.name = "Sara"; a3.accountNumber = 103; a3.balance = 7000;

        // Perform transactions
        a1.deposit(1000);
        a1.withdraw(2000);
        a1.transfer(a2, 1500);

        // Display updated balances
        a1.display();
        a2.display();
        a3.display();
    }
}