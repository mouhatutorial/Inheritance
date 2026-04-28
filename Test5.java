class Account {
    int accountNumber;
    double balance;

    Account(int accNo, double bal) {
        accountNumber = accNo;
        balance = bal;
    }
}

class SavingsAccount extends Account {
    double interestRate;

    SavingsAccount(int accNo, double bal, double rate) {
        super(accNo, bal);  // calling parent constructor
        interestRate = rate;
    }

    void display() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Balance: " + balance);
        System.out.println("Interest Rate: " + interestRate);
    }
}

public class Test5{
    public static void main(String[] args) {
        SavingsAccount s = new SavingsAccount(12345, 20000, 5.5);
        s.display();
    }
}