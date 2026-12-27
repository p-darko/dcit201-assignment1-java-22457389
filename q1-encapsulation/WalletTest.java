// Name: [Prince Boama-Darko] | Student ID: 22457389 | Question 1
public class WalletTest {
    public static void main(String[] args) {
        MomoWallet wallet1 = new MomoWallet("Prince Boama-Darko", "0551079441", "2345");
        MomoWallet wallet2 = new MomoWallet("Gloria Boama-Darko", "0244966505", "1234");

    
        System.out.println("Valid deposit: " + wallet1.deposit(4000));
        System.out.println("Invalid deposit: " + wallet2.deposit(-500));

        System.out.println("Valid withdrawal: " + wallet1.withdraw(1000, "2345"));
        System.out.println("Invalid withdrawal (wrong pin): " + wallet2.withdraw(200, "0000"));

        System.out.println("Transfer wallet1 to wallet2: " + wallet1.transfer(wallet2, 500, "2345"));

        System.out.println("Withdrawal larger than balance: " + wallet1.withdraw(4001, "2345"));
        System.out.println("Withdrawal that breaks the daily limit: " + wallet1.withdraw(6000, "2345"));

        System.out.println("Change pin with correct old pin: " + wallet1.changePin("2345", "5678"));

        try {
    new MomoWallet("Kwasi Babone", "123456789", "1234");
} catch (IllegalArgumentException e) {
    System.out.println("Invalid phone number caught: " + e.getMessage());
}


        System.out.println(wallet1);
        System.out.println(wallet2);
    }
}
