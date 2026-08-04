package Module1;

public class Bank {
    public static void main(String[] args) {
        BankAccount acc1 = new BankAccount("123456789", "John Doe", 500.00);
        BankAccount acc2 = new BankAccount("97654321", "Rahul Kumar", 1500.00);

        acc1.deposit(2000); // Amount deposited
        System.out.println("Available balance: " + acc1.checkBalance()); // 2500
        acc1.withdraw(1000); // Amount withdrawn

        acc1.transfer(acc2, 1000); // acc1 = 500
        System.out.println("Available balance: " + acc1.checkBalance());
    }
}

class BankAccount {
    private String accountNumber;
    private String accountHolderName;
    private double balance;

    BankAccount(String accountNumber, String accountHolderName, double balance) {
        this.accountNumber = accountNumber;
        this.accountHolderName = accountHolderName;
        this.balance = balance;
    }

    public void displayAccountDetails() {
        System.out.println("Account No. :" + accountNumber);
        System.out.println("Account Holder Name :" + accountHolderName);
    }

    public void deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Amount must be greater than 0.");
            return;
        }
        this.balance += amount;
        System.out.println(amount + " Amount deposited");
    }

    public boolean withdraw(double amount) {

        if (amount <= 0) {
            System.out.println("Invalid amount.");
            return false;
        }

        if (amount > balance) {
            System.out.println("Insufficient balance.");
            return false;
        }

        balance -= amount;

        return true;
    }

    public double checkBalance() {
        return this.balance;
    }

    public void transfer(BankAccount receiver, double amount) {
        if (amount <= 0) {
            System.out.println("Amount cannot be less than 0");
            return;
        }

        if (this.withdraw(amount)) {
            receiver.deposit(amount);
            System.out.println("Amount transferred successfully.");
        } else {
            System.out.println("Transfer failed.");
        }
    }
}