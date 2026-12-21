
// Name: Gyamfi Justice Yeboah
// Student ID: YOUR_STUDENT_ID
// Question 1: Encapsulation

import java.util.Locale;

public class MoMoWallet {

    private String ownerName;
    private final String phoneNumber;
    private String pin;
    private double balance;
    private double withdrawnToday;
    private int transactionCount;

    public static final double DAILY_LIMIT = 5000.0;

    // Constructor
    public MoMoWallet(String ownerName, String phoneNumber, String pin) {

        if (phoneNumber == null || !phoneNumber.matches("0[0-9]{9}")) {
            throw new IllegalArgumentException("Invalid phone number");
        }

        if (pin == null || !pin.matches("[0-9]{4}")) {
            throw new IllegalArgumentException("Invalid PIN");
        }

        this.ownerName = ownerName;
        this.phoneNumber = phoneNumber;
        this.pin = pin;
        this.balance = 0.0;
        this.withdrawnToday = 0.0;
        this.transactionCount = 0;
    }

    // Deposit money
    public boolean deposit(double amount) {

        if (!Double.isFinite(amount) || amount <= 0
                || !Double.isFinite(balance + amount)) {
            return false;
        }

        balance += amount;
        transactionCount++;

        return true;
    }

    // Withdraw money
    public boolean withdraw(double amount, String pin) {

        if (!this.pin.equals(pin)
                || !Double.isFinite(amount)
                || amount <= 0
                || amount > balance
                || withdrawnToday + amount > DAILY_LIMIT) {

            return false;
        }

        balance -= amount;
        withdrawnToday += amount;
        transactionCount++;

        return true;
    }

    // Transfer money to another wallet
    public boolean transfer(MoMoWallet to, double amount, String pin) {

        if (to == null || to == this
                || !Double.isFinite(to.balance + amount)) {
            return false;
        }

        if (!withdraw(amount, pin)) {
            return false;
        }

        return to.deposit(amount);
    }

    // Change wallet PIN
    public boolean changePin(String oldPin, String newPin) {

        if (!pin.equals(oldPin)
                || newPin == null
                || !newPin.matches("[0-9]{4}")) {

            return false;
        }

        pin = newPin;

        return true;
    }

    // Get owner's name
    public String getOwnerName() {
        return ownerName;
    }

    // Get phone number
    public String getPhoneNumber() {
        return phoneNumber;
    }

    // Get wallet balance
    public double getBalance() {
        return balance;
    }

    // Get number of successful transactions
    public int getTransactionCount() {
        return transactionCount;
    }

    // Hide the middle four digits
    public String getMaskedPhone() {

        return phoneNumber.substring(0, 3)
                + "****"
                + phoneNumber.substring(7);
    }

    // Display wallet information
    @Override
    public String toString() {

        return String.format(
                Locale.ROOT,
                "%s (%s): GHS %.2f",
                ownerName,
                getMaskedPhone(),
                balance
        );
    }
}