// Name: [Prince Boama-Darko] | Student ID: 22457389 | Question 1
public class MomoWallet {
    private String ownerName;
    private final String phoneNumber;
    private String pin;
    private double balance;
    private double withdrawnToday;
    private int transactionCount;
    public static final double DAILY_LIMIT = 5000.0;


    MomoWallet(String ownerName, String phoneNumber, String pin) {
        this.ownerName = ownerName;
        this.phoneNumber = phoneNumber;
        if (phoneNumber.length() != 10 || phoneNumber.charAt(0) != '0') {
            throw new IllegalArgumentException("Invalid phone number");
        } 
        this.balance = 0.0;
        this.pin = pin;
        if (pin.length() != 4){
            throw new IllegalArgumentException("Invalid pin");
        }
    }

    boolean deposit(double amount){
        if (amount <= 0) {
            return false;
        }
        else {
            this.balance += amount;
            this.transactionCount++;
            return true;
        }
    }
    boolean withdraw(double amount,String pin){
        if (pin != this.pin) {
            return false;
        }
        else if (amount <= 0 || amount > balance || withdrawnToday + amount > DAILY_LIMIT) {
            return false;
        }
        else {
            this.transactionCount++;
            return true;
        }
    }
    boolean transfer(MomoWallet to, double amount, String pin){
        if (phoneNumber.equals(to.phoneNumber) || to == null) {
            return false;
        }
        else if (pin != this.pin) {
            return false;
        }
        else if (amount <= 0 || amount > balance || withdrawnToday + amount > DAILY_LIMIT) {
            return false;
        }
        else {
        if (this.withdraw(amount, pin)) {
            to.deposit(amount);
            return true;
        }
    }
    return true;
}
    boolean changePin(String oldPin, String newPin){
        if (oldPin != this.pin) {
            return false;
        }
        else if (newPin.length() != 4) {
            return false;
        }
        else {
            this.pin = newPin;
            return true;
        }
    }
    public String getOwnerName() {
        return this.ownerName;
    }
    public String getPhoneNumber() {
        return this.phoneNumber;
    }
    public double getBalance() {
        return this.balance;
    }
    public int getTransactionCount() {
        return this.transactionCount;
    }
    public String getMaskedPhone() {
        return this.phoneNumber.substring(0, 3) + "****" + this.phoneNumber.substring(7);
    }

    @Override
    public String toString() {
        return this.ownerName + " (" + this.getMaskedPhone() + "): " + " " +  "GHS " + String.format("%.2f", this.balance);
    }
         
}


