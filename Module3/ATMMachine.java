package Module3;

public class ATMMachine {

    private String accountNumber;
    private int pin;
    private double balance;

    ATMMachine(String accountNumber, int pin, double balance) {
        this.accountNumber = accountNumber;
        this.pin = pin;
        this.balance = balance;
    }

    public void deposit(double amount) {
        if (amount < 0) {
            System.out.println("Amount cannot be less that 0");
            return;
        }

        this.balance += amount;
        System.out.println("Amount deposited.");
    }

    public void withdraw(double amount) {
        if (amount < 0) {
            System.out.println("Amount cannot be less that 0");
            return;
        }
        if (amount > balance) {
            System.out.println("Amount cannot be greater than balance");
            return;
        }
        this.balance -= amount;
        System.out.println("Amount debited");
    }

    public double checkBalance(int pin) {
        if (pin == this.pin) {
            return this.balance;
        } else {
            System.out.println("Incorrect pin");
            return 0.0;
        }
    }

    public void changePin(int oldPin, int newPin) {
        if (oldPin != pin) {
            System.out.println("Incorrect pin");
            return;
        }
        this.pin = newPin;
        System.out.println("Pin changed successfully.");
    }

    public static void main(String[] args) {
        ATMMachine atm = new ATMMachine("1234567899990", 1234, 500.00);

        System.out.println("Available balance: " + atm.checkBalance(1234));
        atm.deposit(1000);
        atm.withdraw(500);
        atm.changePin(1234, 4321);
        System.out.println("Available balance: " + atm.checkBalance(4321));
    }
}