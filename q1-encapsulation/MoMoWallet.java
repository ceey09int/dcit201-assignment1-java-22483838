// Name: Christian Amponsah
// Student ID: 22483838
// Question: 1 - Encapsulation

import java.util.Locale;

public class MoMoWallet {

    // 1. Private fields
    private String ownerName;
    private final String phoneNumber;
    private String pin;
    private double balance;
    private double withdrawnToday;
    private int transactionCount;

    // Daily withdrawal limit
    public static final double DAILY_LIMIT = 5000.0;


    // 2. Constructor
    public MoMoWallet(String ownerName, String phoneNumber, String pin) {

        if (phoneNumber == null ||
            !phoneNumber.matches("0\\d{9}")) {
            throw new IllegalArgumentException(
                "Phone number must be 10 digits starting with 0."
            );
        }

        if (pin == null || !pin.matches("\\d{4}")) {
            throw new IllegalArgumentException(
                "PIN must contain exactly 4 digits."
            );
        }

        this.ownerName = ownerName;
        this.phoneNumber = phoneNumber;
        this.pin = pin;
        this.balance = 0.0;
        this.withdrawnToday = 0.0;
        this.transactionCount = 0;
    }


    // 3. Deposit method
    public boolean deposit(double amount) {

        if (amount <= 0) {
            return false;
        }

        balance += amount;
        transactionCount++;

        return true;
    }


    // 4. Withdrawal method
    public boolean withdraw(double amount, String pin) {

        if (!this.pin.equals(pin)) {
            return false;
        }

        if (amount <= 0) {
            return false;
        }

        if (amount > balance) {
            return false;
        }

        if (withdrawnToday + amount > DAILY_LIMIT) {
            return false;
        }

        balance -= amount;
        withdrawnToday += amount;
        transactionCount++;

        return true;
    }


    // 5. Transfer method
    public boolean transfer(MoMoWallet to, double amount, String pin) {

        if (to == null || to == this) {
            return false;
        }

        if (!withdraw(amount, pin)) {
            return false;
        }

        if (!to.deposit(amount)) {
            // Restore the sender if the receiver deposit fails.
            balance += amount;
            withdrawnToday -= amount;
            transactionCount--;
            return false;
        }

        return true;
    }


    // 6. Change PIN method
    public boolean changePin(String oldPin, String newPin) {

        if (!this.pin.equals(oldPin)) {
            return false;
        }

        if (newPin == null || !newPin.matches("\\d{4}")) {
            return false;
        }

        this.pin = newPin;

        return true;
    }


    // 7. Getter methods

    public String getOwnerName() {
        return ownerName;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public double getBalance() {
        return balance;
    }

    public int getTransactionCount() {
        return transactionCount;
    }


    // 8. Masked phone number
    public String getMaskedPhone() {

        return phoneNumber.substring(0, 3)
                + "****"
                + phoneNumber.substring(7);
    }


    // 9. Override toString()
    @Override
    public String toString() {

        return String.format(
            Locale.US,
            "%s (%s): GHS %.2f",
            ownerName,
            getMaskedPhone(),
            balance
        );
    }
}
