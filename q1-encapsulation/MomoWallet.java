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
            return true;
        }
    }
    }

