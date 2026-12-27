// Name: Solomon Mawuli Otsyina | Student ID: 22454568 | Question 1

public class MoMoWallet {

    public static final double DAILY_LIMIT = 5000.0;

    private String ownerName;
    private final String phoneNumber;
    private String pin;
    private double balance;
    private double withdrawnToday;
    private int transactionCount;

    public MoMoWallet(String ownerName, String phoneNumber, String pin) {
        if (ownerName == null || ownerName.trim().isEmpty()) {
            throw new IllegalArgumentException("Owner name must not be empty");
        }
        if (phoneNumber == null || !phoneNumber.matches("0\\d{9}")) {
            throw new IllegalArgumentException("Phone number must be 10 digits starting with 0");
        }
        if (!isValidPin(pin)) {
            throw new IllegalArgumentException("PIN must be exactly 4 digits");
        }
        this.ownerName = ownerName;
        this.phoneNumber = phoneNumber;
        this.pin = pin;
        this.balance = 0;
        this.withdrawnToday = 0;
        this.transactionCount = 0;
    }

    // ---------- private helpers ----------
    private static boolean isValidPin(String p) {
        return p != null && p.matches("\\d{4}");
    }

    private boolean pinMatches(String p) {
        return p != null && this.pin.equals(p);
    }

    // ---------- operations ----------
    public boolean deposit(double amount) {
        if (!(amount > 0) || Double.isInfinite(amount)) {
            return false;
        }
        balance += amount;
        transactionCount++;
        return true;
    }

    public boolean withdraw(double amount, String pin) {
        if (!pinMatches(pin)) return false;
        if (!(amount > 0) || Double.isInfinite(amount)) return false;
        if (amount > balance) return false;
        if (withdrawnToday + amount > DAILY_LIMIT) return false;

        balance -= amount;
        withdrawnToday += amount;
        transactionCount++;
        return true;
    }

    public boolean transfer(MoMoWallet to, double amount, String pin) {
        if (to == null) return false;
        if (to == this) return false;
        if (!withdraw(amount, pin)) return false;
        to.deposit(amount);
        return true;
    }

    public boolean changePin(String oldPin, String newPin) {
        if (!pinMatches(oldPin)) return false;
        if (!isValidPin(newPin)) return false;
        this.pin = newPin;
        return true;
    }

    // ---------- getters only (no setBalance, no getPin) ----------
    public String getOwnerName()       { return ownerName; }
    public String getPhoneNumber()     { return phoneNumber; }
    public double getBalance()         { return balance; }
    public int getTransactionCount()   { return transactionCount; }

    public String getMaskedPhone() {
        return phoneNumber.substring(0, 3) + "****" + phoneNumber.substring(7);
    }

    @Override
    public String toString() {
        return String.format(java.util.Locale.US, "%s (%s): GHS %.2f",
                ownerName, getMaskedPhone(), balance);
    }
}